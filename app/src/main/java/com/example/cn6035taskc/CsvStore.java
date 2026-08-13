package com.example.cn6035taskc;

import android.content.Context;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

// all app data read and save in csv, no database is used
public class CsvStore {
    private static final String ORDER_FILE="orders.csv";
    private static List<Car> carCache;

    public static List<Car> loadCars(Context context){
        if(carCache != null){
            return carCache;
        }

        carCache=new ArrayList<>();
        try(BufferedReader reader=new BufferedReader(new InputStreamReader(
                context.getAssets().open("cars.csv"), StandardCharsets.UTF_8))){
            reader.readLine(); // first row is only title
            String line;
            while((line=reader.readLine()) != null){
                List<String> value=splitCsv(line);
                if(value.size() < 15){
                    continue;
                }

                Car car=new Car();
                car.id=value.get(0);
                car.brand=value.get(1);
                car.name=value.get(2);
                car.chassis=value.get(3);
                car.power=value.get(4);
                car.weight=value.get(5);
                car.zeroToHundred=value.get(6);
                car.transmission=value.get(7);
                car.licence=value.get(8);
                car.price=value.get(9);
                car.engine=value.get(10);
                car.drive=value.get(11);
                car.training=value.get(12);
                car.tagline=value.get(13);
                car.imageName=value.get(14);
                carCache.add(car);
            }
        }catch(Exception error){
            error.printStackTrace(); // simple error print for this project
        }
        return carCache;
    }

    public static Car findCar(Context context, String id){
        for(Car car:loadCars(context)){
            if(car.id.equals(id)){
                return car;
            }
        }
        return null;
    }

    public static int imageId(Context context, Car car){
        return context.getResources().getIdentifier(car.imageName, "drawable", context.getPackageName());
    }

    public static List<Order> loadOrders(Context context){
        List<Order> orders=new ArrayList<>();
        File file=new File(context.getFilesDir(), ORDER_FILE);
        if(!file.exists()){
            return orders;
        }

        try(BufferedReader reader=new BufferedReader(new InputStreamReader(
                new FileInputStream(file), StandardCharsets.UTF_8))){
            reader.readLine();
            String line;
            while((line=reader.readLine()) != null){
                List<String> value=splitCsv(line);
                if(value.size() < 11){
                    continue;
                }

                Order order=new Order();
                order.id=value.get(0);
                order.carId=value.get(1);
                order.carName=value.get(2);
                order.driverName=value.get(3);
                order.email=value.get(4);
                order.phone=value.get(5);
                order.duration=value.get(6);
                order.notes=value.get(7);
                order.price=value.get(8);
                order.createdAt=value.get(9);
                order.status=value.get(10);
                // old order is hidden when its car was removed from catalogue
                if(findCar(context, order.carId) != null){
                    orders.add(order);
                }
            }
        }catch(Exception error){
            error.printStackTrace();
        }
        return orders;
    }

    public static void addOrder(Context context, Order order) throws Exception {
        List<Order> orders=loadOrders(context);
        orders.add(0, order);
        saveOrders(context, orders);
    }

    public static Order findOrder(Context context, String id){
        for(Order order:loadOrders(context)){
            if(order.id.equals(id)){
                return order;
            }
        }
        return null;
    }

    public static boolean cancelOrder(Context context, String id){
        List<Order> orders=loadOrders(context);
        boolean removed=false;
        for(int i=orders.size() - 1; i >= 0; i--){
            if(orders.get(i).id.equals(id)){
                orders.remove(i);
                removed=true;
            }
        }
        if(removed){
            try {
                saveOrders(context, orders);
            }catch(Exception error){
                return false;
            }
        }
        return removed;
    }

    private static void saveOrders(Context context, List<Order> orders) throws Exception {
        File file=new File(context.getFilesDir(), ORDER_FILE);
        try(OutputStreamWriter writer=new OutputStreamWriter(
                new FileOutputStream(file, false), StandardCharsets.UTF_8)){
            writer.write("id,car_id,car_name,driver_name,email,phone,duration,notes,price_usd,created_at,status\n");
            for(Order order:orders){
                writer.write(csv(order.id) + "," + csv(order.carId) + "," + csv(order.carName) + "," +
                        csv(order.driverName) + "," + csv(order.email) + "," + csv(order.phone) + "," +
                        csv(order.duration) + "," + csv(order.notes) + "," + csv(order.price) + "," +
                        csv(order.createdAt) + "," + csv(order.status) + "\n");
            }
        }
    }

    // csv have quote when comma or quote is inside the text
    private static String csv(String text){
        if(text == null){
            text="";
        }
        String safe=text.replace("\"", "\"\"");
        return "\"" + safe + "\"";
    }

    private static List<String> splitCsv(String line){
        List<String> value=new ArrayList<>();
        StringBuilder current=new StringBuilder();
        boolean quote=false;
        for(int i=0; i < line.length(); i++){
            char letter=line.charAt(i);
            if(letter == '"'){
                if(quote && i + 1 < line.length() && line.charAt(i + 1) == '"'){
                    current.append('"');
                    i++;
                }else{
                    quote=!quote;
                }
            }else if(letter == ',' && !quote){
                value.add(current.toString());
                current.setLength(0);
            }else{
                current.append(letter);
            }
        }
        value.add(current.toString());
        return value;
    }
}

package com.example.cn6035taskc;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

// adapter make the horizontal car cards
public class CarPagerAdapter extends RecyclerView.Adapter<CarPagerAdapter.CarHolder> {
    public interface CarClick {
        void open(Car car);
    }

    private final List<Car> cars;
    private final CarClick click;

    public CarPagerAdapter(List<Car> cars, CarClick click){
        this.cars=cars;
        this.click=click;
    }

    @NonNull
    @Override
    public CarHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        View view=LayoutInflater.from(parent.getContext()).inflate(R.layout.item_car, parent, false);
        return new CarHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CarHolder holder, int position){
        Car car=cars.get(position);
        holder.brand.setText(car.brand.toUpperCase() + " / " + car.chassis);
        holder.name.setText(car.name);
        holder.tagline.setText(car.tagline);
        holder.image.setImageResource(CsvStore.imageId(holder.itemView.getContext(), car));
        holder.power.setText("POWER\n" + car.power + " hp");
        holder.weight.setText("WEIGHT\n" + car.weight + " kg");
        holder.zero.setText("0-100 KM/H\n" + car.zeroToHundred);
        holder.gearbox.setText("GEARBOX\n" + car.transmission);
        holder.licence.setText("CERTIFICATE\n" + car.licence);
        holder.price.setText("PROGRAMME\n$" + car.price);
        holder.itemView.setOnClickListener(view -> click.open(car));
    }

    @Override
    public int getItemCount(){
        return cars.size();
    }

    static class CarHolder extends RecyclerView.ViewHolder {
        TextView brand;
        TextView name;
        TextView tagline;
        TextView power;
        TextView weight;
        TextView zero;
        TextView gearbox;
        TextView licence;
        TextView price;
        ImageView image;

        CarHolder(View view){
            super(view);
            brand=view.findViewById(R.id.carBrand);
            name=view.findViewById(R.id.carName);
            tagline=view.findViewById(R.id.carTagline);
            image=view.findViewById(R.id.carImage);
            power=view.findViewById(R.id.carPower);
            weight=view.findViewById(R.id.carWeight);
            zero=view.findViewById(R.id.carZero);
            gearbox=view.findViewById(R.id.carGearbox);
            licence=view.findViewById(R.id.carLicence);
            price=view.findViewById(R.id.carPrice);
        }
    }
}

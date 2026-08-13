package com.example.cn6035taskc;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

// same car data is used, but booking data is read only here
public class OrderDetailActivity extends HomepageActivity {
    private Order order;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_detail);
        bottomNav(false);

        order=CsvStore.findOrder(this, getIntent().getStringExtra("order_id"));
        if(order == null){
            finish();
            return;
        }

        Car car=CsvStore.findCar(this, order.carId);
        if(car != null){
            ImageView image=findViewById(R.id.orderDetailImage);
            image.setImageResource(CsvStore.imageId(this, car));
        }

        ((TextView) findViewById(R.id.orderDetailCar)).setText(order.carName);
        ((TextView) findViewById(R.id.orderDetailId)).setText(order.id + "  /  " + order.status);

        String carLine="";
        if(car != null){
            carLine="Power: " + car.power + " hp\n" +
                    "0-100 km/h: " + car.zeroToHundred + "\n" +
                    "Transmission: " + car.transmission + "\n" +
                    "Award: " + car.licence + "\n\n";
        }

        ((TextView) findViewById(R.id.orderDetailBody)).setText(carLine +
                "Driver: " + order.driverName + "\nEmail: " + order.email + "\nPhone: " + order.phone +
                "\nDuration: " + order.duration + "\nTraining price: $" + order.price +
                "\nCreated: " + order.createdAt + "\nNotes: " + (order.notes.isEmpty() ? "None" : order.notes));

        findViewById(R.id.backButton).setOnClickListener(view -> finish());
        findViewById(R.id.cancelButton).setOnClickListener(view -> new AlertDialog.Builder(this)
                .setTitle("Cancel this order?")
                .setMessage("This action removes the reservation from orders.csv and cannot be undone.")
                .setNegativeButton("KEEP ORDER", null)
                .setPositiveButton("CANCEL ORDER", (dialog, which) -> cancel())
                .show());
    }

    private void cancel(){
        if(CsvStore.cancelOrder(this, order.id)){
            Toast.makeText(this, "Order cancelled.", Toast.LENGTH_SHORT).show();
            finish();
        }else{
            Toast.makeText(this, "Order could not be cancelled.", Toast.LENGTH_SHORT).show();
        }
    }
}

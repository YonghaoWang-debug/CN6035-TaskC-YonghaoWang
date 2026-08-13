package com.example.cn6035taskc;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

// this page show car information and can make booking
public class DetailActivity extends HomepageActivity {
    private Car car;
    private EditText nameInput, emailInput, phoneInput, notesInput;
    private Spinner duration;
    private CheckBox safety;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
        bottomNav(true);
        car=CsvStore.findCar(this, getIntent().getStringExtra("car_id"));
        if(car == null){
            finish();
            return;
        }

        findViewById(R.id.backButton).setOnClickListener(view -> finish());
        ((TextView) findViewById(R.id.detailBrand)).setText(car.brand.toUpperCase() + " / " + car.chassis);
        ((TextView) findViewById(R.id.detailName)).setText(car.name);
        ((ImageView) findViewById(R.id.detailImage)).setImageResource(CsvStore.imageId(this, car));
        ((TextView) findViewById(R.id.detailSpecs)).setText(
                "Engine: " + car.engine + "\nDrive: " + car.drive + "\nPower: " + car.power + " hp\n" +
                "Weight: " + car.weight + " kg\n0-100 km/h: " + car.zeroToHundred + "\nTransmission: " + car.transmission);
        ((TextView) findViewById(R.id.detailTraining)).setText(
                "Course: " + car.training.replace(";", "\n•") + "\n\nAward: " + car.licence + "\nPrice: $" + car.price);

        nameInput=findViewById(R.id.driverName);
        emailInput=findViewById(R.id.driverEmail);
        phoneInput=findViewById(R.id.driverPhone);
        notesInput=findViewById(R.id.driverNotes);
        duration=findViewById(R.id.durationSpinner);
        safety=findViewById(R.id.safetyCheck);
        String[] durationValue={"1 day / foundation", "2 days / advanced", "3 days / licence intensive"};
        duration.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, durationValue));
        Button button=findViewById(R.id.bookButton);
        button.setOnClickListener(view -> createBooking());
    }

    private void createBooking(){
        String driver=nameInput.getText().toString().trim();
        String email=emailInput.getText().toString().trim();
        String phone=phoneInput.getText().toString().trim();
        if(TextUtils.isEmpty(driver) || TextUtils.isEmpty(email) || TextUtils.isEmpty(phone)){
            Toast.makeText(this, "Please complete name, email and phone.", Toast.LENGTH_SHORT).show();
            return;
        }
        if(!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()){
            emailInput.setError("Please enter a valid email");
            return;
        }
        if(!safety.isChecked()){
            Toast.makeText(this, "Please confirm the safety rule.", Toast.LENGTH_SHORT).show();
            return;
        }

        Order order=new Order();
        order.id="CN-" + new SimpleDateFormat("yyMMdd-HHmmss", Locale.US).format(new Date());
        order.carId=car.id;
        order.carName=car.fullName();
        order.driverName=driver;
        order.email=email;
        order.phone=phone;
        order.duration=duration.getSelectedItem().toString();
        order.notes=notesInput.getText().toString().trim();
        order.price=car.price;
        order.createdAt=new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US).format(new Date());
        order.status="RESERVED";

        try {
            CsvStore.addOrder(this, order);
            new AlertDialog.Builder(this)
                    .setTitle("Reservation successful")
                    .setMessage("Your training request " + order.id + " is stored on this device.\n\nOur pit team will contact you before payment.")
                    .setPositiveButton("VIEW ORDERS", (dialog, which) -> startActivity(new android.content.Intent(this, OrdersActivity.class)))
                    .setNegativeButton("STAY HERE", null)
                    .show();
        }catch(Exception error){
            Toast.makeText(this, "Could not save the order.", Toast.LENGTH_LONG).show();
        }
    }
}

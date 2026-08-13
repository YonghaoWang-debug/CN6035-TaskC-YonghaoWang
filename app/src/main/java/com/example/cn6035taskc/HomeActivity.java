package com.example.cn6035taskc;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.viewpager2.widget.ViewPager2;

import java.util.List;

// first activity show all cars by swipe
public class HomeActivity extends HomepageActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        bottomNav(true);

        List<Car> cars=CsvStore.loadCars(this);
        ViewPager2 pager=findViewById(R.id.carPager);
        TextView indicator=findViewById(R.id.pageIndicator);
        pager.setAdapter(new CarPagerAdapter(cars, car->{
            Intent detail=new Intent(this, DetailActivity.class);
            detail.putExtra("car_id", car.id);
            startActivity(detail);
        }));
        pager.setOffscreenPageLimit(2);
        pager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback(){
            @Override public void onPageSelected(int position){
                indicator.setText(String.format("%02d / %02d", position + 1, cars.size()));
            }
        });
    }
}

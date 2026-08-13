package com.example.cn6035taskc;

import android.content.Intent;
import android.graphics.Color;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

// every page use same bottom menu from here
public abstract class HomepageActivity extends AppCompatActivity {
    protected void bottomNav(boolean homeSelected){
        View home=findViewById(R.id.navHome);
        View orders=findViewById(R.id.navOrders);
        TextView homeText=findViewById(R.id.navHomeText);
        TextView ordersText=findViewById(R.id.navOrdersText);
        if(homeSelected){
            homeText.setTextColor(Color.rgb(255, 90, 31));
        }else{
            ordersText.setTextColor(Color.rgb(255, 90, 31));
        }
        home.setOnClickListener(view->{
            Intent intent=new Intent(this, HomeActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });
        orders.setOnClickListener(view->{
            Intent intent=new Intent(this, OrdersActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });
    }
}

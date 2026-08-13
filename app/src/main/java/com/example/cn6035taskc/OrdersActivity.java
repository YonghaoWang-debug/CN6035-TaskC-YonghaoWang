package com.example.cn6035taskc;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

// this screen show all booking saved in csv
public class OrdersActivity extends HomepageActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_orders);
        bottomNav(false);
    }

    @Override
    protected void onResume(){
        super.onResume();
        List<Order> orders=CsvStore.loadOrders(this);
        RecyclerView list=findViewById(R.id.ordersList);
        View empty=findViewById(R.id.emptyOrders);
        list.setLayoutManager(new LinearLayoutManager(this));
        list.setAdapter(new OrderAdapter(orders, order->{
            Intent detail=new Intent(this, OrderDetailActivity.class);
            detail.putExtra("order_id", order.id);
            startActivity(detail);
        }));
        empty.setVisibility(orders.isEmpty() ? View.VISIBLE : View.GONE);
        list.setVisibility(orders.isEmpty() ? View.GONE : View.VISIBLE);
    }
}

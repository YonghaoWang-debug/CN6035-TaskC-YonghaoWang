package com.example.cn6035taskc;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

// order list adapter is only display, it cannot edit any order
public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.OrderHolder> {
    public interface OrderClick {
        void open(Order order);
    }

    private final List<Order> orders;
    private final OrderClick click;

    public OrderAdapter(List<Order> orders, OrderClick click){
        this.orders=orders;
        this.click=click;
    }

    @NonNull
    @Override
    public OrderHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        return new OrderHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_order, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull OrderHolder holder, int position){
        Order order=orders.get(position);
        Car car=CsvStore.findCar(holder.itemView.getContext(), order.carId);
        if(car != null){
            holder.image.setImageResource(CsvStore.imageId(holder.itemView.getContext(), car));
        }
        holder.car.setText(order.carName);
        holder.meta.setText(order.duration + "\n" + order.createdAt + "  •  " + order.id);
        holder.price.setText("$" + order.price);
        holder.itemView.setOnClickListener(view -> click.open(order));
    }

    @Override
    public int getItemCount(){
        return orders.size();
    }

    static class OrderHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView car;
        TextView meta;
        TextView price;

        OrderHolder(View view){
            super(view);
            image=view.findViewById(R.id.orderImage);
            car=view.findViewById(R.id.orderCar);
            meta=view.findViewById(R.id.orderMeta);
            price=view.findViewById(R.id.orderPrice);
        }
    }
}

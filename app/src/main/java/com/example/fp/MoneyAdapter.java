package com.example.fp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MoneyAdapter extends RecyclerView.Adapter<MoneyAdapter.MoneyViewHolder> {
    private List<MoneyItem> moneyList;

    public MoneyAdapter(List<MoneyItem> moneyList) {
        this.moneyList = moneyList;
    }

    @Override
    public MoneyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_money, parent, false);  // Create layout file for each item
        return new MoneyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(MoneyViewHolder holder, int position) {
        MoneyItem item = moneyList.get(position);
        holder.dateText.setText(item.getDate());
        holder.typeText.setText(item.getType());
        holder.amountText.setText(String.valueOf(item.getAmount()));
    }

    @Override
    public int getItemCount() {
        return moneyList.size();
    }

    public static class MoneyViewHolder extends RecyclerView.ViewHolder {
        public TextView dateText;
        public TextView typeText;
        public TextView amountText;

        public MoneyViewHolder(View view) {
            super(view);
            dateText = view.findViewById(R.id.text_date);
            typeText = view.findViewById(R.id.text_type);
            amountText = view.findViewById(R.id.text_amount);
        }
    }
}


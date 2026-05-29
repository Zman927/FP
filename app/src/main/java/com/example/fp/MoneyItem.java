package com.example.fp;

public class MoneyItem {
    private String date;
    private int inout;
    private String type;
    private int amount;

    public MoneyItem(String date, int inout, String type, int amount) {
        this.date = date;
        this.inout = inout;
        this.type = type;
        this.amount = amount;
    }

    public String getDate() {
        return date;
    }

    public int getInout() {
        return inout;
    }

    public String getType() {
        return type;
    }

    public int getAmount() {
        return amount;
    }
}

package com.example.projectjava.bean;

public class ThingBean {
    private String id;
    private String name;
    private int price;
    private int mall_price;

    public ThingBean(String id, String name, int price, int mall_price) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.mall_price = mall_price;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public int getMall_price() {
        return mall_price;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void setMall_price(int mall_price) {
        this.mall_price = mall_price;
    }
}

package com.example.fjnuserviceapp.base.entity;

import java.util.Date;
import java.util.List;

public class CanteenMenu {
    private String id;
    private String canteenName;     // 食堂名称（如“南区食堂”）
    private Date date;              // 菜单日期
    private List<String> dishes;    // 菜品列表

    // 构造函数
    public CanteenMenu() {}

    public CanteenMenu(String id, String canteenName, Date date, List<String> dishes) {
        this.id = id;
        this.canteenName = canteenName;
        this.date = date;
        this.dishes = dishes;
    }

    // Getters & Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCanteenName() { return canteenName; }
    public void setCanteenName(String canteenName) { this.canteenName = canteenName; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public List<String> getDishes() { return dishes; }
    public void setDishes(List<String> dishes) { this.dishes = dishes; }
}

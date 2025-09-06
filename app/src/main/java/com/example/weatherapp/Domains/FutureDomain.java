package com.example.weatherapp.Domains;

public class FutureDomain {

    private String day;
    private String picPath;
    private String status;
    private int highTemp;
    private int lowTemp;

    public FutureDomain(String day, int highTemp, int lowTemp, String picPath, String status) {
        this.day = day;
        this.highTemp = highTemp;
        this.lowTemp = lowTemp;
        this.picPath = picPath;
        this.status = status;
    }

    public String getDay() {
        return day;
    }

    public void setDay(String day) {
        this.day = day;
    }

    public int getHighTemp() {
        return highTemp;
    }

    public void setHighTemp(int highTemp) {
        this.highTemp = highTemp;
    }

    public int getLowTemp() {
        return lowTemp;
    }

    public void setLowTemp(int lowTemp) {
        this.lowTemp = lowTemp;
    }

    public String getPicPath() {
        return picPath;
    }

    public void setPicPath(String picPath) {
        this.picPath = picPath;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
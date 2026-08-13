package com.example.cn6035taskc;

// this class just keep one car information from csv file
public class Car {
    public String id;
    public String brand;
    public String name;
    public String chassis;
    public String power;
    public String weight;
    public String zeroToHundred;
    public String transmission;
    public String licence;
    public String price;
    public String engine;
    public String drive;
    public String training;
    public String tagline;
    public String imageName;

    // full name is use many page so put it here
    public String fullName(){
        return brand + " " + name;
    }
}

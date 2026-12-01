/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab05;

/**
 *
 * @author ahmed-khalil-omrani
 */
public class Oven extends Product{
    public static final double VAT = 0.05;
    private String brand;
    private int power;             
    private int grillPower;        
    private double minTemperature;
    private double maxTemperature; 

    public Oven(String brand, int power, int grillPower, double minTemperature, double maxTemperature, int reference, String name, double salesPrice, int quantityInStock, String description) {
        super(reference, name, salesPrice, quantityInStock, description);
        this.brand = brand;
        this.power = power;
        this.grillPower = grillPower;
        this.minTemperature = minTemperature;
        this.maxTemperature = maxTemperature;
    }

    public static double getVAT() {
        return VAT;
    }

    public String getBrand() {
        return brand;
    }

    public int getPower() {
        return power;
    }

    public int getGrillPower() {
        return grillPower;
    }

    public double getMinTemperature() {
        return minTemperature;
    }

    public double getMaxTemperature() {
        return maxTemperature;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setPower(int power) {
        this.power = power;
    }

    public void setGrillPower(int grillPower) {
        this.grillPower = grillPower;
    }

    public void setMinTemperature(double minTemperature) {
        this.minTemperature = minTemperature;
    }

    public void setMaxTemperature(double maxTemperature) {
        this.maxTemperature = maxTemperature;
    }

    @Override
    public String toString() {
        return super.toString()+"Oven{" + "brand=" + brand + ", power=" + power + ", grillPower=" + grillPower + ", minTemperature=" + minTemperature + ", maxTemperature=" + maxTemperature + '}';
    }

    @Override
    public double calculateSalesPriceIncludingTax() {
        return getSalesPrice() * (1 + VAT);
    }
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab05;


/**
 *
 * @author ahmed-khalil-omrani
 */
public class Microwave extends Product {
    public static final double VAT = 0.10;
    private String brand;
    private double trayDiameter; 
    private double capacity;     
    private int power;

    public Microwave(String brand, double trayDiameter, double capacity, int power, int reference, String name, double salesPrice, int quantityInStock, String description) {
        super(reference, name, salesPrice, quantityInStock, description);
        this.brand = brand;
        this.trayDiameter = trayDiameter;
        this.capacity = capacity;
        this.power = power;
    }

    public static double getVAT() {
        return VAT;
    }

    public String getBrand() {
        return brand;
    }

    public double getTrayDiameter() {
        return trayDiameter;
    }

    public double getCapacity() {
        return capacity;
    }

    public int getPower() {
        return power;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setTrayDiameter(double trayDiameter) {
        this.trayDiameter = trayDiameter;
    }

    public void setCapacity(double capacity) {
        this.capacity = capacity;
    }

    public void setPower(int power) {
        this.power = power;
    }

    @Override
    public String toString() {
        return super.toString()+"Microwave{" + "brand=" + brand + ", trayDiameter=" + trayDiameter + ", capacity=" + capacity + ", power=" + power + '}';
    }
     @Override
    public double calculateSalesPriceIncludingTax() {
        return getSalesPrice() * (1 + VAT);
    }
    
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab05;

/**
 *
 * @author ahmed-khalil-omrani
 */
public abstract class  Product {
    private int reference;
    private String name;
    private double salesPrice;
    private int quantityInStock;
     private String description="No description";
     
     /**
      * 
      * @param reference
      * @param name
      * @param salesPrice
      * @param quantityInStock
      * @param description 
      */
    public Product(int reference, String name, double salesPrice, int quantityInStock, String description) {
        this.reference = reference;
        this.name = name;
        this.salesPrice = salesPrice;
        this.quantityInStock = quantityInStock;
        this.description = description;
    }

    public Product() {
    }

    public int getReference() {
        return reference;
    }

    public String getName() {
        return name;
    }

    public double getSalesPrice() {
        return salesPrice;
    }

    public int getQuantityInStock() {
        return quantityInStock;
    }

    public String getDescription() {
        return description;
    }

    public void setReference(int Reference) {
        this.reference = Reference;
    }

    public void setName(String Name) {
        this.name = Name;
    }

    public void setSalesPrice(double salesPrice) {
        this.salesPrice = salesPrice;
    }

    public void setQuantityInStock(int quantityInStock) {
        this.quantityInStock = quantityInStock;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    
    public String toString() {
        return "Product{" + "reference=" + reference + ", name=" + name + ", salesPrice=" + salesPrice + ", quantityInStock=" + quantityInStock + ", description=" + description + '}';
    }
     public abstract double calculateSalesPriceIncludingTax();
     
  
}

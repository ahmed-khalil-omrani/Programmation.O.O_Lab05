/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab05;
import java.util.ArrayList;
/**
 *
 * @author ahmed-khalil-omrani
 */
public class Store {
    ArrayList<Product>products;
    
    public Store(){
        products=new ArrayList<Product>();   
    }
    
    public void modifyStockQuantity(Product product,int quantity){
        product.setQuantityInStock(quantity);
    }
    public Product searchProductByReference(int reference){
        for(Product p : products)
            if(p.getReference()==reference)
                return p;
        return null;
    }
    
    public void displayProducts(){
           for(Product p : products)
            System.out.println(p.toString());
    }
    public void addProduct(Product p){
        products.add(p);
    }
}

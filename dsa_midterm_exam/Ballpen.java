/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dsa_midterm_exam;

/**
 *
 * @author User
 */
public class Ballpen {
    public String brand;
    public String color;
    public double tipSize;
    public double price;
    
    public Ballpen (String brand, String color, double tipSize, double price) {
        this.brand = brand;
        this.color = color;
        this.tipSize = tipSize;
        this.price = price;
    }
    public Ballpen(){
        
    }
    @Override
    public String toString(){
        String info = String.format(
                "BRAND: %-15s COLOR: %-15s TIPSIZE: %-15s  PRICE: %.2f",
                brand, color, tipSize, price
        );
        return info;
        
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tuboproblem1;

/**
 *
 * @author User
 */
public abstract class Vehicle {
    private String brand;
    private String model;
    private int year;
    public Engine engine;

    public Vehicle(String brand, String model) {
        this.brand = brand;
        this.model = model;
        this.engine = engine;
        
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public Engine getEngine() {
        return engine;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    public abstract void startEngine();
    
    public abstract void stopEngine();

    @Override
    public String toString() {
        return "Brand: " + brand + "\n" +
               "Model: " + model + "\n" +  
               "Year: " + year + "\n" + 
               "Engine: " + engine;
    }
    
    
}

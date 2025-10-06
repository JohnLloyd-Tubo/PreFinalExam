/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tuboproblem1;

/**
 *
 * @author User
 */
public class Car extends Vehicle {
    private int numdoors;

    public Car(int numdoors, String brand, String model) {
        super(brand, model);
        this.numdoors = numdoors;
    }

    public int getNumdoors() {
        return numdoors;
    }

    public void setNumdoors(int numdoors) {
        this.numdoors = numdoors;
    }

    @Override
    public String toString() {
        return "Number of Doors: " + numdoors + "\n" +
               "Brand: " + getBrand() + "\n" +
               "Model: " + getModel() + "\n"; 
                
    }

    
    
    @Override
    public void startEngine() {  
        if (engine == null ) {
            System.out.println("No Engine");   
        }
        else{

            System.out.println("Have Engine");
        }
        
    }

    @Override
    public void stopEngine() {
        System.out.println("Engine is stoped.");
    }
}

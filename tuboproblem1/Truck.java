/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tuboproblem1;

/**
 *
 * @author User
 */
public class Truck extends Vehicle{
    private int maxload;

    public Truck(int maxload, String brand, String model) {
        super(brand, model);
        this.maxload = maxload;
    }

    public int getMaxload() {
        return maxload;
    }

    public void setMaxload(int maxload) {
        this.maxload = maxload;
    }

    @Override
    public String toString() {
        return "Maxload: " + maxload + "\n" + 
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

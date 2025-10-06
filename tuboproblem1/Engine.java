/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tuboproblem1;

/**
 *
 * @author User
 */
public class Engine {
    private int horsepower;
    private String fueltype;

    public Engine(int horsepower, String fueltype) {
        this.horsepower = horsepower;
        this.fueltype = fueltype;
    }

    public int getHorsepower() {
        return horsepower;
    }

    public void setHorsepower(int horsepower) {
        this.horsepower = horsepower;
    }

    public String getFueltype() {
        return fueltype;
    }

    public void setFueltype(String fueltype) {
        this.fueltype = fueltype;
    }

    @Override
    public String toString() {
//        return "Engine{" + "horsepower=" + horsepower + ", fueltype=" + fueltype + '}';
        
        return "Horsepower: " + horsepower + "\n" +
                "Fuel Type: " + fueltype + "\n";
                
    }
    
    
}

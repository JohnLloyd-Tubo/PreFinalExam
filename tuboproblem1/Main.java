/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tuboproblem1;

/**
 *
 * @author User
 */
public class Main {
    public static void main(String[] args) {
//        Engine e = new Engine(200, "Honda");
        
        Car c = new Car(4, " Toyota ", "jsaldns");
        System.out.println(c);
        c.startEngine();
        c.stopEngine();
        System.out.println();
        
        System.out.println("Updated");
        
        Truck t = new Truck(10, "Honda", "12312");
        System.out.println(t);
        t.startEngine();
        t.stopEngine();
        
    }
}

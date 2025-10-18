/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package animal;

/**
 *
 * @author 62852
 */
public abstract class Animal {
    protected int legs;
    
    protected Animal(int legs){
        this.legs = legs;
    }
    
    public void walk(){
        System.out.println("Walking...");
    }
    
    public abstract void eat();
}

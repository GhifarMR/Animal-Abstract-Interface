/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package animal;

/**
 *
 * @author 62852
 */
public class Cat extends Animal implements Pet{
    private String name;
    
    public Cat(String name){
        super(4);
        this.name = name;
    }
    
    public Cat(){
        super(4);
    }
    
    @Override
    public String getName(){
        return name;
    }
    
    @Override
    public void setName(String name){
        this.name = name;
    }
    
    @Override
    public void play(){
        System.out.println("Playing...");
    }
    
    @Override
    public void eat(){
        System.out.println("Eating...");
    }
}

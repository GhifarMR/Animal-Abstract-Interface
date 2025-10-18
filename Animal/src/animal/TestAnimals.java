/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package animal;

/**
 *
 * @author 62852
 */
public class TestAnimals {
    public static void main(String args[]){
        Fish d = new Fish();        
        Cat c = new Cat();
        Animal a = new Fish();
        Animal e = new Spider();
        Pet p = new Cat();
        
        System.out.println("Fish (d)");
        d.setName("Lyly");
        System.out.println("Name is " + d.getName());
        d.play();
        d.walk();
        d.eat();
        System.out.println("-----------------------------");
        
        System.out.println("Cat (c)");
        c.setName("Zuzu");
        System.out.println("Name is " + c.getName());
        c.play();
        c.eat();
        c.walk();
        System.out.println("-----------------------------");
        
        System.out.println("Fish (Animal a)");
        a.walk();
        a.eat();
        System.out.println("-----------------------------");
        
        System.out.println("Spider (Animal e)");
        e.walk();
        e.eat();
        System.out.println("-----------------------------");
        
        System.out.println("Cat (Pet p)");
        p.setName("Baba");
        System.out.println("Pet name is " + p.getName());
        p.play();
    }
}

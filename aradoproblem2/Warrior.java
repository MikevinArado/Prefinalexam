/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aradoproblem2;

/**
 *
 * @author User
 */
public class Warrior {
   private int armor_strength;
   private String name;
   private int health;
   private int attack;
   private int defend;
   private int toString;

    public int getAttack() {
        return attack;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public int getDefend() {
        return defend;
    }

    public void setDefend(int defend) {
        this.defend = defend;
    }

    public int getToString() {
        return toString;
    }

    public void setToString(int toString) {
        this.toString = toString;
    }

    @Override
    public String toString() {
        return "Warrior{" + "armor_strength=" + armor_strength + ", name=" + name + ", health=" + health + ", attack=" + attack + ", defend=" + defend + ", toString=" + toString + '}';
    }
   
        
    }
    
    
    
    


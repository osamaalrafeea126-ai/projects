/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaapplication13;

/**
 *
 * @author LAPTOP KING
 */
public abstract class Item {
  protected String id ;
  protected String title;
  protected String specialization;
  protected int year;

    public Item(String id, String title,String specialization , int year) {
        this.id = id;
        this.title = title;
        this.specialization=specialization;
        this.year = year;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getSpecialization() {
        return specialization;
    }
    
    public void printInfo(){
        System.out.println("ID :"+ id +" "+"Title :"+title +" "+"Year :"+year);
    }
  
    
}

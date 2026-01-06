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
public class Book extends Item{
    private String author;
    private int pages;
    private String publisher;

    public Book(String author, int pages, String publisher, String id, String title,String specialization, int year) {
        super(id, title,specialization, year);
        this.author = author;
        this.pages = pages;
        this.publisher = publisher;
    }
    
    @Override
    public void printInfo(){
        super.printInfo();
        System.out.println("Author :"+author+" "+"Pages :"+pages+"Publisher :"+publisher); 
    }
    
}

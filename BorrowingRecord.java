/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaapplication13;

import java.time.LocalDate;

/**
 *
 * @author LAPTOP KING
 */
public class BorrowingRecord {
     Item item;
    private LocalDate borrowedDate;
    private LocalDate returnedDate;

    public BorrowingRecord(Item item) {
        this.item = item;
        this.borrowedDate=LocalDate.now();
        this.returnedDate=null;
    }
    public void returnedTime(){
        this.returnedDate=LocalDate.now();//لما استدعي هي الدالة وقتها رح يتسجل تاريخ الارجاع يللي هو الان وقت ما استدعيت
    } 
    public void display() {
    if (returnedDate != null) {
        System.out.println( item.getTitle()
            + " | Borrowed: " + borrowedDate
            + " | Returned: " + returnedDate);
    } else {
        System.out.println(  item.getTitle()
            + " | Borrowed: " + borrowedDate
            + " | Not returned yet");
    }
}


    public Item getItem() {
        return item;
    }

    public LocalDate getBorrowedDate() {
        return borrowedDate;
    }

    public LocalDate getReturnedDate() {
        return returnedDate;
    }
    
    public boolean isLate(){
        return LocalDate.now().isAfter(borrowedDate.plusDays(7));
        
    }
    
    
}

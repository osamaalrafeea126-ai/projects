/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaapplication13;

import java.util.ArrayList;
//import java.util.logging.Logger;

/**
 *
 * @author LAPTOP KING
 */
public class Memmber {
    private String memmberid;
    private String name;
     ArrayList<BorrowingRecord>borrowings=new ArrayList<>();

    public Memmber(String memmberid, String name) {
        this.memmberid = memmberid;
        this.name = name;
        this.borrowings=new ArrayList<>();
    }
    public void BorrowItem(Item item){ //دالة من اجل اعارة العنصر 
        if(borrowings.size()<3){
            borrowings.add(new BorrowingRecord(item));
        System.out.println(name +"Borrowed" + item.getTitle());
            for(BorrowingRecord br:borrowings){
                if(br.getItem().equals(item)){
                    System.out.println(br.getBorrowedDate());
                }
            }
        
        }else
            System.out.println("you can not borrow anymore");
            
    }/*
    public void returnitem(String itemId){//دالة من اجل ارجاع العنصر
        for( BorrowingRecord j:borrowings){
            if(j.item.id.equals(itemId)){
                borrowings.remove(j);
            System.out.println(name+"returned:"+j.item.title);
            for(BorrowingRecord br:borrowings){
                if( )
            }
             }else
                System.out.println("Item is not found in borrowed list");
        }
    }
*/
    public void returnitem(String itemId){
        BorrowingRecord t=null;
        for( BorrowingRecord j:borrowings){
            if(j.getItem().getId().equals(itemId) && j.getReturnedDate()==null){
                j.returnedTime();//نسجل تاريخ الارجاع
                System.out.println("Retured on :"+j.getReturnedDate());
                System.out.println(name +" returned:" +j.getItem().title);
                System.out.println("The Returned element is:"+j);
                t=j;
                
            }else
                System.out.println("Item is not found in borrowed list or already returned!");
            
            }
         borrowings.remove(t);
    
    
        }
        
    
    public void showBorrowed(){//عرض الاعضاء والكتب المعارة لديهم
        System.out.println(name+"borrowed :");
        for(BorrowingRecord r:borrowings)
        {
            System.out.println("-"+r.item.title + "on :"+r.getBorrowedDate());
         }
    }
    
    
    public void listBorrowings(){//عرض ماتم وضعه داخل  الborrowings
        for(BorrowingRecord i:borrowings){
             i.display();
        }
        
    }
    public void showislateItem(){//عرض الكتب المتأخرة
        for(BorrowingRecord H:borrowings){
            if(H.isLate())
                System.out.println(H.item.title +"(is late)");
        }
    }

    public String getName() {
        return name;
    }

    public String getMemmberid() {
        return memmberid;
    }
    
   
    
    @Override
    public String toString() {
        return "Memmber{" + "memmberid=" + memmberid + ", name=" + name + ", borrowings=" + borrowings + '}';
    }
    
    
}

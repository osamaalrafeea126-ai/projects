/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package libraryproject;

import java.util.Scanner;

/**
 *
 * @author amalb
 */
public class Date {
    
    private int year;
    private int month;
    private int day;

    public Date() {
    }

    public Date(int year) {
        this.year = year;
    }

    public Date(int year, int month) {
        this.year = year;
        this.month = month;
    }

    public Date(int year, int month, int day) {
        this.year = year;
        this.month = month;
        this.day = day;
    }

    public static boolean comperData(Date a, Date b) {
        if (((a.year) - (b.year)) == -1) {
            if (a.month - b.month == -11) {
                if (a.day - b.day <= 25) {
                    return true;
                }
            }
        } else if (a.year - b.year == 0) {
            if (a.month - b.month == -1) {
                if (a.month == 1 || a.month == 3 || a.month == 5 || a.month == 7 || a.month == 8 || a.month == 10 || a.month == 12) {
                    if (a.day - b.day <= 25) {
                        return true;
                    }
                } else if (a.month == 4 || a.month == 6 || a.month == 9 || a.month == 11) {
                    if (a.day - b.day >= 24) {
                        return true;
                    }
                } else if (a.month == 2) {
                    if (a.day - b.day <= 22) {
                        return true;
                    }
                }
            } else if (a.month - b.month == 0) {
                if (a.day - b.day == -7) {
                    return true;
                }
            }

        }
        return false;
    }

    public static Date toDay() {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter today's date year : ");
        int y = in.nextInt();
        System.out.print("Month : ");
        int m = in.nextInt();
        System.out.print(" Day : ");
        int d = in.nextInt();
        Date a = new Date(y, m, d);
        return a;

    }
    public static Date creatDate(){
        Scanner in =new Scanner (System.in);
        int y=0,m=0,d=0;
        System.out.print("enter year : ");
        y=in.nextInt();
        System.out.print("\nMonth : ");
        m=in.nextInt();
        System.out.print("\nDay : ");
        d=in.nextInt();
        return new Date(y,m,d);
    }
    public void printDate(){
        System.out.print("[ Year : "+year+", Month : "+month+", Day : "+day+" ]");
    }

    @Override
    public String toString() {
        return "Date{" + "year=" + year + ", month=" + month + ", day=" + day + '}';
    }

    
    


    
}

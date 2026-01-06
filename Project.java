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
public class Project extends Item {
    private String team;
    private String level;

    public Project(String team, String level, String id, String title,String specialization, int year) {
        super(id, title, specialization,year);
        this.team = team;
        this.level = level;
    }

    public String getLevel() {
        return level;
    }
    
    @Override
    public void printInfo(){
        super.printInfo();
        System.out.println("Team :"+team+" "+"level :"+level);
    }
    
}

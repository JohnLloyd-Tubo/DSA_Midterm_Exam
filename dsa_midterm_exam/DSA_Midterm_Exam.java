/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dsa_midterm_exam;

/**
 *
 * @author Tubo
 */
public class DSA_Midterm_Exam {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Ballpen pen1 = new Ballpen("Panda", "Blue", 0.7, 10.00);
        Ballpen pen2 = new Ballpen("HVIB", "Black", 0.8, 8.00);
        Ballpen pen3 = new Ballpen("Sign Pen", "Black", 0.5, 15.00);
        Ballpen pen4 = new Ballpen("Pilot", "Red", 0.9, 12.00);
        
        
        Ballpen[] ballpen = new Ballpen[10];
        
        Array list = new Array(ballpen);
        list.addElement(pen1);
        list.addElement(pen2);
        list.addElement(pen3);
        
        System.out.println("List of Ballpens");
        list.showElement();
        
        list.addElementAfter(pen4, 1);
        System.out.println("Updated List of Ballpens");
        list.showElement();
        
        list.deleteElementAt(1);
        System.out.println("Updated List");
        list.showElement();
        
    }
    
}

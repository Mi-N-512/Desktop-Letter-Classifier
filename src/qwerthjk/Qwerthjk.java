/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package qwerthjk;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class Qwerthjk {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       boolean test ;
        char ch = JOptionPane.showInputDialog("Enter a letter").charAt(0);
        
        
        while (ch != '*')
        {
        
        test = Character.isLetter(ch);
            System.out.println(ch + " is letter " + test );
        ch = JOptionPane.showInputDialog("Enter a character ").charAt(0);
        
        
        
        
        
        }
        
        
    }
    
}

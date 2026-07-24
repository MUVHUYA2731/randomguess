/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.randomguess;

import javax.swing.JOptionPane;

public class RANDOMGUESS {
    public static void main(String[] args) {
        
        // First dialog box - ask user to think of a number
        JOptionPane.showMessageDialog(null, 
            "Think of a number between 1 and 10");
        
        // Generate random number between 1 and 10
        int randomNumber = 1 + (int)(Math.random() * 10);
        
        // Second dialog box - show the random number
        JOptionPane.showMessageDialog(null, 
            "The number is " + randomNumber);
    }
}
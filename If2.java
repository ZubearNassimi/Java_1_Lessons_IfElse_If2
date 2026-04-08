package Lessons.IfElse;

import javax.swing.*;

public class If2
{
    public static void main(String[]args)
    {
        String input1=JOptionPane.showInputDialog("Please enter a number");
        int i=Integer.parseInt(input1);

        if(i>=0&&i<=10)
            System.out.println(i+" is an integer between 0 and 10");

        System.out.println("Statement at the bottom of if block");

    }
}

package com.pluralsight;

import  java.util.Scanner;

public class payroll {

    public static void main(String[] args) {

        // Variables
        String name;

        double hours;
        double payRate;
        double overTime;
        double finalPay;

        // Create Scanner
        Scanner myObj = new Scanner(System.in);

        // Ask User for Name
        System.out.print("What is your name? ");
        name = myObj.nextLine();

        // Ask User for hours worked
        System.out.print("Enter hours worked: ");
        hours = myObj.nextDouble();

        // Ask User for their Pay Rate
        System.out.print("Enter your pay rate: ");
        payRate = myObj.nextDouble();

        // Starts if statement, if hours is less than or equal to 40 and pay rate is more than 0
        if (hours <= 40 && payRate > 0) {
            finalPay = hours * payRate;

            System.out.print(name + " your pay for this term is: " + finalPay);
        }
        // Starts else if statement, if hours is more than 40 and pay rate is more than 0
        else if (hours > 40 && payRate > 0) {

            finalPay = Math.min(hours, 40) * payRate;

            overTime = Math.max(0, hours - 40) * (payRate * 1.5);

            finalPay = finalPay + overTime;

            System.out.print(name + " your pay for this term with overtime is: $" + finalPay);
        }
        // If nothing is true it sends invalid input
        else {
            System.out.println("Invalid input");
        }
        myObj.close();
    }
}

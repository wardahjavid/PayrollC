package com.pluralsight;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter your name: ");
        String name = input.nextLine();
        System.out.println("Please enter the hours worked: ");
        double hours = input.nextDouble();
        System.out.println("Please enter the pay rate: ");
        double rate = input.nextDouble();
        System.out.println("Please enter the gross pay: ");
        //double grossPay = hoursWorked * payRate;

        double grossPay;
        if (hours > 40) {
            grossPay = 40 * rate + (hours - 40) * 1.5 * rate;
        } else {
            grossPay = hours * rate;
            }


        System.out.println("Name: " + name);
        System.out.println("Gross Pay: $" + String.format("%.2f", grossPay));

        input.close();

        }

}

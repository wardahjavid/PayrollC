package com.pluralsight;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter your name: ");
        String name = Scanner.nextLine();
        System.out.println("Please enter the hours worked: ");
        double hoursWorked = Scanner.nextDouble();
        System.out.println("Please enter the pay rate: ");
        double payRate = Scanner.nextDouble();
        System.out.println("Please enter the gross pay: ");
        double grossPay = hoursWorked * payRate;

}

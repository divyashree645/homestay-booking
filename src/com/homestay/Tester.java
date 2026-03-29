package com.homestay;

import com.homestay.RoomDetails;

import java.util.Scanner;

public class Tester {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            // Taking input from user
            System.out.print("Enter Customer Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Room Type (Standard/Deluxe/Cottage): ");
            String roomType = sc.nextLine();

            System.out.print("Enter Number of Extra Persons: ");
            int extraPersons = sc.nextInt();

            System.out.print("Enter Number of Days of Stay: ");
            int days = sc.nextInt();

            // Create object
            RoomDetails room = new RoomDetails(
                    name, roomType, extraPersons, days);

            // Calculate bill
            float totalBill = room.calculateBill();

            // Display output
            if (totalBill != -1) {
                System.out.println("BillId: " + room.getBillId());
                System.out.println("Customer Name: " + room.getCustomerName());
                System.out.println("No. of days of Stay: " + room.getNoOfDaysOfStay());
                System.out.println("Total Bill: " + totalBill);
            }
        } catch (Exception e) {
            System.out.println("Invalid input! Please enter correct data.");
        } finally {
            sc.close();
        }
    }
}
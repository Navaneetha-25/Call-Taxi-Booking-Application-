package com.taxi.main;

import java.util.Scanner;

import com.taxi.service.TaxiService;

public class Main {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Call Taxi Booking Application");
		System.out.println("Enter number of taxi:");
		int taxiCount=sc.nextInt();
		TaxiService taxiService= new TaxiService(taxiCount);
		
		while(true) {
			System.out.println("\n1.Booking Taxi");
			System.out.println("2.Display Taxi Details");
			System.out.println("3.Exit");
			
			System.out.println("Choose option:");
			int choice=sc.nextInt();
			
			switch(choice) {
			
			case 1: System.out.println("Enter CustomerID:");
			int customerId=sc.nextInt();
			System.out.println("Enter Pickup Point(A-F):");
			char from=sc.next().toUpperCase().charAt(0);
			System.out.println("Enter Drop Point(A-F):");
			char to=sc.next().toUpperCase().charAt(0);
			System.out.println("Enter Pickup Time(Hour format):");
			int pickupTime=sc.nextInt();
	
			taxiService.bookingTaxi(customerId, from, to, pickupTime);
			break;
			
			case 2: taxiService.displayTaxiDetails();
			break;
			
			case 3: sc.close();
			System.exit(0);
			break;
			
			default: System.out.println("Invalid Choice!");
			}
		}
	}
}

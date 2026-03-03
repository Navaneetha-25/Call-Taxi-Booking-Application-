package com.taxi.service;

import java.util.ArrayList;
import java.util.List;

import com.taxi.entity.Booking;
import com.taxi.entity.Taxi;

public class TaxiService {
	private List<Taxi> taxis=new ArrayList<>();
	private int bookingCounter=1;
	
	public TaxiService(int taxiCount) {
		for(int i=1;i<=taxiCount;i++) {
			taxis.add(new Taxi(i));
		}
	}
	
	private int calculateDistance(char from,char to) {
		return Math.abs(from-to)*15;
	}
	
	private int calculateFare(int distance) {
		if(distance<=5) return 100;
		return 100+(distance-5)*10;
	}
	
	private int calculateDropTime(int pickupTime,char from,char to) {
		return pickupTime+Math.abs(from-to);
	}
	
	public void bookingTaxi(int customerId,char from,char to,int pickupTime) {
		Taxi bestTaxi=null;
		int minDistance=Integer.MAX_VALUE;
		int minEarnings=Integer.MAX_VALUE;
		
		for(Taxi taxi:taxis) {
			if(taxi.getFreeTime()<=pickupTime) {
				int distance=Math.abs(taxi.getCurrentLocation()-from);
				
				if(distance<minDistance || (distance==minDistance && taxi.getTotalEarnings()<minEarnings)){
					minDistance=distance;
					minEarnings=taxi.getTotalEarnings();
					bestTaxi=taxi;
				}
			}
		}
		
		if(bestTaxi==null) {
			System.out.println("Booking Rejected.No Taxi Available.");
			return;
		}
		
		int distance=calculateDistance(from,to);
		int fare=calculateFare(distance);
		int dropTime=calculateDropTime(pickupTime,from,to);
		
		Booking booking=new Booking(bookingCounter++,customerId,from,to,pickupTime,dropTime,fare);
		
		bestTaxi.updateTaxi(to,  dropTime,fare, booking);
		System.out.println("Taxi-"+bestTaxi.getTaxiId()+" is allotted.");
	}
	
	public void displayTaxiDetails() {
		for(Taxi taxi:taxis) {
			if(taxi.getBookings().isEmpty()) continue;
			
			System.out.println("\nTaxi-"+taxi.getTaxiId()+"Total Earnings:Rs."+taxi.getTotalEarnings());
			System.out.println("BookingID CustomerID From To Pickup Drop Amount");
			for(Booking b:taxi.getBookings()) {
				System.out.println(b.getBookingId()+"\t\t"+b.getCustomerId()+"\t"+b.getFrom()+" "+b.getTo()+"\t"+b.getPickupTime()+"\t"+b.getDropTime()+"\t"+b.getAmount());
			}
		}
	}
}


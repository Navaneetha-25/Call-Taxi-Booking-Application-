package com.taxi.entity;

import java.util.ArrayList;
import java.util.List;

public class Taxi {
	private int taxiId;
	private char currentLocation;
	private int freeTime;
	private int totalEarnings;
	
	private List<Booking> bookings=new ArrayList<>();

	public Taxi(int taxiId) {
		this.taxiId = taxiId;
		this.currentLocation = 'A';
		this.freeTime = 0;
		this.totalEarnings = 0;
	}

	public int getTaxiId() {
		return taxiId;
	}

	public void setTaxiId(int taxiId) {
		this.taxiId = taxiId;
	}

	public char getCurrentLocation() {
		return currentLocation;
	}

	public void setCurrentLocation(char currentLocation) {
		this.currentLocation = currentLocation;
	}

	public int getFreeTime() {
		return freeTime;
	}

	public void setFreeTime(int freeTime) {
		this.freeTime = freeTime;
	}

	public int getTotalEarnings() {
		return totalEarnings;
	}

	public void setTotalEarnings(int totalEarnings) {
		this.totalEarnings = totalEarnings;
	}

	public List<Booking> getBookings() {
		return bookings;
	}

	public void setBookings(List<Booking> bookings) {
		this.bookings = bookings;
	}
	
	public void updateTaxi(char currentLocation,int freeTime,int amount,Booking booking) {
		this.currentLocation=currentLocation;
		this.freeTime=freeTime;
		this.totalEarnings+=amount;
		this.bookings.add(booking);
	}
}

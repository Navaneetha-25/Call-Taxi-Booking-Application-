package com.taxi.entity;

public class Booking {
	private int bookingId;
	private int customerId;
	private char from;
	private char to;
	private int pickupTime;
	private int dropTime;
	private double amount;
	
	public Booking(int bookingId, int customerId, char from, char to, int pickupTime, int dropTime, double amount) {
		super();
		this.bookingId = bookingId;
		this.customerId = customerId;
		this.from = from;
		this.to = to;
		this.pickupTime = pickupTime;
		this.dropTime = dropTime;
		this.amount = amount;
	}

	public int getBookingId() {
		return bookingId;
	}

	public void setBookingId(int bookingId) {
		this.bookingId = bookingId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public char getFrom() {
		return from;
	}

	public void setFrom(char from) {
		this.from = from;
	}

	public char getTo() {
		return to;
	}

	public void setDrop(char to) {
		this.to = to;
	}

	public int getPickupTime() {
		return pickupTime;
	}

	public void setPickupTime(int pickupTime) {
		this.pickupTime = pickupTime;
	}

	public int getDropTime() {
		return dropTime;
	}

	public void setDropTime(int dropTime) {
		this.dropTime = dropTime;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

}

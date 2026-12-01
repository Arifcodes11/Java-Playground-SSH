package com.beanscope.practice08;

public class Ticket {
	private static int count = 0;

	private int ticketId;

	public Ticket() {
		count++;
		ticketId = count;
	}

	public void showTicket() {
		System.out.println("Ticket ID : " + ticketId);
	}
	public static int getCount() {
		return count;
	}
}

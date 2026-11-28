package com.practice6;

public class BookShelf {

	int numberOfShelves;
	int totalBooks;
	String material;

	public BookShelf(int numberOfShelves, int totalBooks, String material) {
		this.numberOfShelves = numberOfShelves;
		this.totalBooks = totalBooks;
		this.material = material;
	}

	public String displayBookShelf() {
		return "Number of Shelves : " + numberOfShelves + "\nTotal Books : " + totalBooks + "\nMaterial : "
				+ material;
	}
}

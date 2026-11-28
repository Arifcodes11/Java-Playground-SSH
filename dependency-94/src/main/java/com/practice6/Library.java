package com.practice6;

public class Library {
	String libraryName;
	String location;

	BookShelf bookShelf;

	public Library(String libraryName, String location, BookShelf bookShelf) {
		this.libraryName = libraryName;
		this.location = location;
		this.bookShelf = bookShelf;
	}

	public void displayLibrary() {
		System.out.println("Library Name : " + libraryName);
		System.out.println("Location : " + location);
		System.out.println(bookShelf.displayBookShelf());
	}
}

package hust.soict.dsai.aims.media;

import java.util.*;

public class Book extends Media {
	private List<String> authors = new ArrayList<String>();
	
	public Book(String title, String category, float cost) {
		super(title, category, cost);
	}

	public void addAuthor(String author) {
		 if (!authors.contains(author)) {
			 authors.add(author);
			 System.out.println("The author has been added");
			 return;
		 }
		 System.out.println("The author is already in the authors list");
	}
	
	public void removeAuthor(String author) {
		if (authors.contains(author)) {
			authors.remove(author);
			System.out.println("The author has been removed.");
			return;
		}
		System.out.println("The author is not in the authors list.");
	}
	
	public String toString() {
		String s = "";
		s += "Title: " + getTitle();
		s += "\nCategory: " + getCategory();
		s += "\nCost: " + getCost();
		s += "\nAuthor list: " + authors;
		return s;
	}
}

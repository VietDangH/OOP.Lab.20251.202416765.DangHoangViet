package hust.soict.dsai.aims.cart;
import java.util.ArrayList;

import hust.soict.dsai.aims.media.Media;

public class Cart {
	private ArrayList<Media> itemsOrdered = new ArrayList<Media>();
	
	public void addMedia(Media media) {
		 if (!itemsOrdered.contains(media)) {
			 itemsOrdered.add(media);
			 System.out.println("The media has been added");
			 return;
		 }
		 System.out.println("The media is already in the list");
	}
	
	public void removeMedia(Media media) {
		if (itemsOrdered.contains(media)) {
			itemsOrdered.remove(media);
			System.out.println("The media has been removed.");
			return;
		}
		System.out.println("The media is not in the list.");
	}
	
	public float totalCost() {
		float s = 0;
		for (Media i: itemsOrdered) {
			s += i.getCost();
		}
		return s;
	}

	public void print() {
		System.out.println("***********************CART***********************");
		System.out.println("Ordered Items: ");
		for (Media i: itemsOrdered) {
			System.out.println(i.toString());
		}
		System.out.println("Total cost: " + totalCost());
		System.out.println("**************************************************");
	}
	
	public void searchByID(int id) {
		for (Media i: itemsOrdered) {
			if (i.isMatch(id)) {
				System.out.println(i.toString());
				return;
			}
			System.out.println("Not found");
		}
	}
	
	public void searchByTitle(String title) {
		for (Media i: itemsOrdered) {
			if (i.isMatch(title)) {
				System.out.println(i.toString());
				return;
			}
			System.out.println("Not found");
		}
	}
}
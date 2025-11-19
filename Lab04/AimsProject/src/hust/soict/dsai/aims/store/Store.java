package hust.soict.dsai.aims.store;

import java.util.ArrayList;
import hust.soict.dsai.aims.media.Media;

public class Store {
	private ArrayList<Media> itemsInStore = new ArrayList<Media>();
	
	public void addMedia(Media media) {
		 if (!itemsInStore.contains(media)) {
			 itemsInStore.add(media);
			 System.out.println("The media has been added");
			 return;
		 }
		 System.out.println("The media is already in the list");
	}
	
	public void removeMedia(Media media) {
		if (itemsInStore.contains(media)) {
			itemsInStore.remove(media);
			System.out.println("The media has been removed.");
			return;
		}
		System.out.println("The media is not in the list.");
	}
	
	public void displayStore() {
        System.out.println("\nCurrent Media in Store:");
        for (Media i: itemsInStore) {
			System.out.println(i.toString());
		}
    }
}

package hust.soict.dsai.aims.screen;

import hust.soict.dsai.aims.disc.DigitalVideoDisc;
import hust.soict.dsai.aims.store.Store;

public class Main {
	public static void main(String[] args) {
		Store store = new Store();
		DigitalVideoDisc d = new DigitalVideoDisc("Title", "Category", 4, 4, "Director");
		store.addMedia(d);
		DigitalVideoDisc e = new DigitalVideoDisc("Tile", "ategory", 4, 4, "Diector");
		store.addMedia(e);
		
		new StoreScreen(store);
//		Cart cart = new Cart();
//		DigitalVideoDisc d = new DigitalVideoDisc("Title", "Category", 4, 4, "Director");
//		cart.addMedia(d);
//		DigitalVideoDisc e = new DigitalVideoDisc("Tile", "ategory", 4, 4, "Diector");
//		cart.addMedia(e);
//		
//		new CartScreen(cart);
	}
	
}

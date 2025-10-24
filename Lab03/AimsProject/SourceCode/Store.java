package hust.soict.dsai.aims.store;
import hust.soict.dsai.aims.disc.DigitalVideoDisc;

public class Store {
	public static final int MAX_ITEMS = 100;
	private DigitalVideoDisc itemInStore[] = new DigitalVideoDisc[MAX_ITEMS];
	private int qtyItems = 0;
	
	public void addDVD(DigitalVideoDisc disc) {
		if (qtyItems < MAX_ITEMS) {
			itemInStore[qtyItems] = disc;
			qtyItems++;
			System.out.println("The disc " + disc.getTitle() + " has been added");
		}
		else {
			System.out.println("The number of items in store is almost full");
		}
	}
	
	public void removeDVD(DigitalVideoDisc disc) {
		for (int i=0; i<qtyItems; i++) {
			if (itemInStore[i].equals(disc)) {
				for (int j=i; j<qtyItems-1; j++) {
					itemInStore[j] = itemInStore[j+1];
				}
				qtyItems--;
				System.out.println("The disc " + disc.getTitle() + " has been deleted");
				return;
			}
		}
		System.out.println("The given disc cannot be found");
	}
	
	public void displayStore() {
        System.out.println("\nCurrent DVDs in Store:");
        for (int i = 0; i < qtyItems; i++) {
            System.out.println(itemInStore[i].toString());
        }
    }
}

package hust.soict.dsai.aims.cart;
import hust.soict.dsai.aims.disc.DigitalVideoDisc;

public class Cart {
	public static final int MAX_NUMBERS_ORDERED = 20;
	private DigitalVideoDisc itemOrdered[] = new DigitalVideoDisc[MAX_NUMBERS_ORDERED];
	private int qtyOrdered = 0;
	
	public void addDigitalVideoDisc(DigitalVideoDisc disc) {
		if (qtyOrdered < MAX_NUMBERS_ORDERED) {
			itemOrdered[qtyOrdered] = disc;
			qtyOrdered++;
			System.out.println("The disc " + disc.getTitle() + " has been added");
		}
		else {
			System.out.println("The cart is almost full");
		}
	}
	
//	public void addDigitalVideoDisc(DigitalVideoDisc[] dvdList) {
//		int n = dvdList.length;
//		if (qtyOrdered+n <= MAX_NUMBERS_ORDERED) {
//			for (int i=0; i<n; i++) {
//				addDigitalVideoDisc(dvdList[i]);
//			}
//		}
//		else {
//			System.out.println("There is not enough space");
//		}
//	}
	
	public void addDigitalVideoDisc(DigitalVideoDisc... dvds) {
		int n = dvds.length;
		if (qtyOrdered+n <= MAX_NUMBERS_ORDERED) {
			for (DigitalVideoDisc i: dvds) {
				addDigitalVideoDisc(i);
			}
		}
		else {
			System.out.println("There is not enough spacet");
		}
	}
	
	public void addDigitalVideoDisc(DigitalVideoDisc dvd1, DigitalVideoDisc dvd2){
		if (qtyOrdered+2 <= MAX_NUMBERS_ORDERED) {
			addDigitalVideoDisc(dvd1);
			addDigitalVideoDisc(dvd2);
		}
		else {
			System.out.println("There is not enough space");
		}
	}
	
	public void removeDigitalVideoDisc(DigitalVideoDisc disc) {
		for (int i=0; i<qtyOrdered; i++) {
			if (itemOrdered[i].equals(disc)) {
				for (int j=i; j<qtyOrdered-1; j++) {
					itemOrdered[j] = itemOrdered[j+1];
				}
				qtyOrdered--;
				System.out.println("The disc " + disc.getTitle() + " has been deleted");
				return;
			}
		}
		System.out.println("The given disc cannot be found");
	}
	
	public float totalCost() {
		float sum = 0;
		for (int i=0; i<qtyOrdered; i++) {
			sum += itemOrdered[i].getCost();
		}
		return sum;
	}

	public void displayCartItems() {
		System.out.println("--------------------------------------");
		if (qtyOrdered == 0) {
			System.out.print("The cart is empty");
			return;
		}
		System.out.printf("%-3s %-20s %7s%n", "No", "Title", "Cost");
		for (int i=0; i<qtyOrdered; i++) {
			System.out.printf("%-3d %-20s %7.2f%n", (i+1), itemOrdered[i].getTitle(), itemOrdered[i].getCost());
		}
		System.out.println("--------------------------------------");
	}
	
	public void print() {
		System.out.println("***********************CART***********************");
		System.out.println("Ordered Items: ");
		for (int i=0; i<qtyOrdered; i++) {
			System.out.println((i+1) + ". " + itemOrdered[i].toString());
		}
		System.out.println("Total cost: " + totalCost());
		System.out.println("**************************************************");
	}
	
	public void searchByID(int id) {
		for (int i=0; i<qtyOrdered; i++) {
			if (itemOrdered[i].isMatch(id)) {
				System.out.println(itemOrdered[i].toString());
				return;
			}
			System.out.println("Not found");
		}
	}
	
	public void searchByTitle(String title) {
		for (int i=0; i<qtyOrdered; i++) {
			if (itemOrdered[i].isMatch(title)) {
				System.out.println(itemOrdered[i].toString());
				return;
			}
			System.out.println("Not found");
		}
	}
}
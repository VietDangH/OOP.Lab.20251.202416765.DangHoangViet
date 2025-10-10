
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
}

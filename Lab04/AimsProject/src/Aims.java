import java.util.Scanner;

public class Aims {
	public static void showMenu() {
		System.out.println("AIMS: ");
		System.out.println("--------------------------------");
		System.out.println("1. View store");
		System.out.println("2. Update store");
		System.out.println("3. See current cart");
		System.out.println("0. Exit");
		System.out.println("--------------------------------");
		System.out.println("Please choose a number: 0-1-2-3");
	}
	
	public static void storeMenu() {
		System.out.println("Options: ");
		System.out.println("--------------------------------");
		System.out.println("1. See a media's details");
		System.out.println("2. Add a media to cart");
		System.out.println("3. Play a media");
		System.out.println("4. See current cart");
		System.out.println("0. Back");
		System.out.println("--------------------------------");
		System.out.println("Please choose a number: 0-1-2-3-4");
	}
	
	public static void mediaDetailsMenu() {
		System.out.println("Options: ");
		System.out.println("--------------------------------");
		System.out.println("1. Add to cart");
		System.out.println("2. Play");
		System.out.println("0. Back");
		System.out.println("--------------------------------");
		System.out.println("Please choose a number: 0-1-2");
	}
	
	public static void cartMenu() {
		System.out.println("Options: ");
		System.out.println("--------------------------------");
		System.out.println("1. Filter medias in cart");
		System.out.println("2. Sort medias in cart");
		System.out.println("3. Remove media from cart");
		System.out.println("4. Play a media");
		System.out.println("5. Place order");
		System.out.println("0. Back");
		System.out.println("--------------------------------");
		System.out.println("Please choose a number: 0-1-2-3-4-5");
	}
	
	public static void viewStore(Store store, Cart cart) {
		int choice = -1;
		String title;
		Media m;
		Scanner scanner = new Scanner(System.in);
		
		while (choice != 0) {
            storeMenu();
            choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                    System.out.println("Please enter the title of the media");
                    title = scanner.next();
                    m = store.searchByTitle(title);
					if (m == null) {
                        System.out.println("Media not found");
                    } 
					else {
						System.out.println(m.toString());;
						mediaAction(m, cart);
                    }
                    break;

                case 2:
                    System.out.println("Please enter the title of the media");
                    title = scanner.next();
					m = store.searchByTitle(title);
					if (m == null) {
                        System.out.println("Media not found");
                    } 
					else {
                        cart.addMedia(m);
						if (m instanceof DigitalVideoDisc) {
							System.out.println("The number of DVDs in the cart is:  " + cart.countDVDs());
						}
                    }
                    break;

                case 3:
                   	System.out.println("Please enter the title of the media");
                    title = scanner.next();
					m = store.searchByTitle(title);
					if (m == null) {
                        System.out.println("Media not found");
                    } 
					else if (m instanceof Playable) {
                        ((Playable) m).play();
                    } else {
                        System.out.println("This media cannot be played");
                    }
                    break;

				case 4:
					viewCart(cart);
					break;

                default:
                    break;
            }
        }

		scanner.close();
	}
	
	public static void mediaAction(Media m, Cart cart) {
		int choice = -1;
		Scanner scanner = new Scanner(System.in);

		while (choice != 0) {
			mediaDetailsMenu();
			choice = scanner.nextInt();

			switch (choice) {
				case 1:
					cart.addMedia(m);
					break;
				
				case 2:
					if (m instanceof Playable) {
						((Playable)m).play();
					}
					else {
						System.out.println("This media cannot be played!");
					}
				default:
					break;
			}
		}
		scanner.close();
	}

	public static void updateStore(Store store) {
		int choice = -1;
		String title;
		Media m;
		Scanner scanner = new Scanner(System.in);
		
		while (choice != 0) {
			System.out.println("1. Add media");
        	System.out.println("2. Remove media");
        	System.out.println("0. Back");
			choice = scanner.nextInt();
			if (choice == 1) {
				System.out.print("Please enter the title of the media: ");
				title = sc.next();
				m = store.searchByTitle(title);
				if (m == null) {
                    System.out.println("Media not found");
                } 
				else {
					store.addMedia(m);
                }
			} 
			else if (choice == 2) {
				System.out.print("Please enter the title of the media: ");
				title = sc.next();
				if (m == null) {
                    System.out.println("Media not found");
                } 
				else {
					store.removeMedia(m);
                }
        	}
		}
	}
	
	public static void viewCart(Cart cart) {
		int choice = -1;
		String title;
		Media m;
		Scanner scanner = new Scanner(System.in);
		cart.print();

		while (choice != 0) {
            cartMenu();
            choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
					filterInCart(cart);
                    break;

                case 2:
                    sortInCart(cart);
                    break;

                case 3:
                   	System.out.println("Please enter the title of the media");
                    title = scanner.next();
					m = cart.searchByTitle(title);
					if (m == null) {
                        System.out.println("Media not found");
                    } 
					else {
						cart.removeMedia(m);
					}
                    break;

				case 4:
					System.out.println("Please enter the title of the media");
                    title = scanner.next();
					m = cart.searchByTitle(title);
					if (m == null) {
                        System.out.println("Media not found");
                    } 
					else if (m instanceof Playable) {
                        ((Playable) m).play();
                    } else {
                        System.out.println("This media cannot be played");
                    }
					break;

				case 5:
					System.out.println("Done");

                default:
                    break;
            }
        }

		scanner.close();
	}

	public static void filterInCart(Cart cart) {
		int choice = -1;
		Scanner scanner = new Scanner(System.in);

		while (choice != 0) {
			System.out.println("1. Filter by ID");
        	System.out.println("2. Filter by Title");
        	System.out.println("0. Back");
			choice = scanner.nextInt();
			if (choice == 1) {
				System.out.print("Please enter the ID of the media: ");
				int id = scanner.nextInt();
				for (Media i: cart.filterById(id)) {
					i.toString();
				}
			} 
			else if (choice == 2) {
				System.out.print("Please enter the title of the media: ");
				String title = scanner.next();
				for (Media i: cart.filterById(title)) {
					i.toString();
				}
        	}
		}
	}

	public static void sortInCart(Cart cart) {
		int choice = -1;
		Scanner scanner = new Scanner(System.in);
		
		while (choice != 0) {
			System.out.println("1. Sort by cost");
        	System.out.println("2. Sort by title");
        	System.out.println("0. Back");

			choice = scanner.nextInt();

			if (choice == 1) {
				cart.sortByCost();
				cart.print();
			} 
			else if (choice == 2) {
				cart.sortByTitle();
				cart.print();
        	}
		}

		scanner.close();
	}
	public static void main(String[] args) {
		Store store = new Store();     
        Cart cart = new Cart();
		int choice = -1;
		Scanner scanner = new Scanner(System.in);
		
		while (choice != 0) {
			showMenu();
			choice = scanner.nextInt();

			switch (choice) {
				case 1:
					viewStore(store, cart);
					break;

				case 2:
					updateStore(store);
					break;
				
				case 3:
					viewCart(cart);
					break;

				case 0:
					System.out.print("Existing");
					break;

				default:
					break;
			}
		}
		
		scanner.close();
	}
}

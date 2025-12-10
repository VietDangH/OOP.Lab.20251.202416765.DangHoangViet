package hust.soict.dsai.aims;

import java.util.Scanner;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.disc.DigitalVideoDisc;
import hust.soict.dsai.aims.exception.PlayerException;
import hust.soict.dsai.aims.media.Book;
import hust.soict.dsai.aims.media.CompactDisc;
import hust.soict.dsai.aims.media.Media;
import hust.soict.dsai.aims.media.Playable;
import hust.soict.dsai.aims.store.Store;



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
	
	public static void viewStore(Store store, Cart cart, Scanner scanner) {
		int choice = -1;
		String title;
		Media m;
		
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
						mediaAction(m, cart, scanner);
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
						System.out.println("The number of DVDs in the cart is:  " + cart.countDVDs());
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
                        try {
                            ((Playable) m).play();
                        } catch (PlayerException ex) {
                            System.err.println(ex.getMessage());
                        }
                    } else {
                        System.out.println("This media cannot be played");
                    }
                    break;

				case 4:
					viewCart(cart, scanner);
					break;

				case 0:
					break;

                default:
                    break;
            }
        }
	}
	
	public static void mediaAction(Media m, Cart cart, Scanner scanner) {
		int choice = -1;

		while (choice != 0) {
			mediaDetailsMenu();
			choice = scanner.nextInt();

			switch (choice) {
				case 1:
					cart.addMedia(m);
					break;
				
				case 2:
				    if (m instanceof Playable) {
				        try {
				            ((Playable)m).play();
				        } catch (PlayerException ex) {
				            System.err.println(ex.getMessage());
				        }
				    }
				    else {
				        System.out.println("This media cannot be played!");
				    }
				    break;

				default:
					break;
			}
		}
	}

	public static void updateStore(Store store, Scanner scanner) {
		int choice = -1;
		String title, director;
		Media m;
		
		while (choice != 0) {
			System.out.println("1. Add media");
        	System.out.println("2. Remove media");
        	System.out.println("0. Back");
			choice = scanner.nextInt();
			if (choice == 1) {
				System.out.println("Please choose the type of the media: ");
				System.out.println("1. Book");
        		System.out.println("2. Digital Video Disc");
				System.out.println("3. Compact Disc");
        		System.out.println("0. Back");
				int choosenType = scanner.nextInt();
				System.out.println("Please enter the title of the media: ");
				title = scanner.next();
				System.out.println("Please enter the category of the media: ");
				String category = scanner.next();
				System.out.println("Please enter the cost of the media: ");
				float cost = scanner.nextFloat();
				switch (choosenType) {
					case 1:
						m = new Book(title, category, cost);
						store.addMedia(m);
						break;

					case 2:
						System.out.println("Please enter the length of the media: ");
						int length = scanner.nextInt();
						System.out.println("Please enter the director of the media: ");
						director = scanner.next();
						m = new DigitalVideoDisc(title, category, cost, length, director);
						store.addMedia(m);
						break;

					case 3:
						System.out.println("Please enter the director of the media: ");
						director = scanner.next();
						System.out.println("Please enter the artist of the media: ");
						String artist = scanner.next();
						m = new CompactDisc(title, category, cost, 0, director, artist);
						store.addMedia(m);
						break;

					default:
						break;
				}
			} 
			else if (choice == 2) {
				System.out.println("Please enter the title of the media: ");
				title = scanner.next();
				m = store.searchByTitle(title);
				if (m == null) {
                    System.out.println("Media not found");
                } 
				else {
					store.removeMedia(m);
                }
        	}
		};
	}
	
	public static void viewCart(Cart cart, Scanner scanner) {
		int choice = -1;
		String title;
		Media m;
		cart.print();

		while (choice != 0) {
            cartMenu();
            choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
					filterInCart(cart, scanner);
                    break;

                case 2:
                    sortInCart(cart, scanner);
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
                        try {
                            ((Playable) m).play();
                        } catch (PlayerException ex) {
                            System.err.println(ex.getMessage());
                        }
                    }
                    else {
                        System.out.println("This media cannot be played");
                    }
                    break;

				case 5:
					System.out.println("Done");

                default:
                    break;
            }
        };
	}

	public static void filterInCart(Cart cart, Scanner scanner) {
		int choice = -1;

		while (choice != 0) {
			System.out.println("1. Filter by ID");
        	System.out.println("2. Filter by Title");
        	System.out.println("0. Back");
			choice = scanner.nextInt();
			if (choice == 1) {
				System.out.println("Please enter the ID of the media: ");
				int id = scanner.nextInt();
				for (Media i: cart.filterById(id)) {
					i.toString();
				}
			} 
			else if (choice == 2) {
				System.out.println("Please enter the title of the media: ");
				String title = scanner.next();
				for (Media i: cart.filterByTitle(title)) {
					System.out.println(i.toString());
				}
        	}
			else {
				break;
			}
		}
	}

	public static void sortInCart(Cart cart, Scanner scanner) {
		int choice = -1;
		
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
			else {
				break;
			}
		}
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
					viewStore(store, cart, scanner);
					break;

				case 2:
					updateStore(store, scanner);
					break;
				
				case 3:
					viewCart(cart, scanner);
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

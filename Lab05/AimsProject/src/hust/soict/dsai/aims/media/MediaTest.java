package hust.soict.dsai.aims.media;

import java.util.*;

import hust.soict.dsai.aims.disc.DigitalVideoDisc;

public class MediaTest {
	public static void main (String[] args) {
		List<Media> mediae = new ArrayList<Media>();
		
		CompactDisc cd = new CompactDisc("CD", "CD", 10.5f, 5, "CD", "CD");
		DigitalVideoDisc dvd = new DigitalVideoDisc("DVD", "DVD", 15.9f, 15, "DVD");
		Book book = new Book("Book", "Book", 16.6f);
		
		mediae.add(cd);
		mediae.add(dvd);
		mediae.add(book);
		
		for (Media m: mediae) {
			System.out.println(m.toString() + "\n");
		}
	}
}

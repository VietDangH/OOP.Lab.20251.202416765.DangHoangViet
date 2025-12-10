package hust.soict.dsai.aims.disc;

import hust.soict.dsai.aims.exception.PlayerException;
import hust.soict.dsai.aims.media.Disc;
import hust.soict.dsai.aims.media.Playable;

public class DigitalVideoDisc extends Disc implements Playable {
	
	public DigitalVideoDisc(String title, String category, float cost, int length, String director) {
		super(title, category, cost, length, director);
	}
	
	@Override
	public String toString() {
		String s = "";
		s += "Title: " + getTitle();
		s += "\nCategory: " + getCategory();
		s += "\nDirector: " + getDirector();
		s += "\nLength: " + getLength();
		s += "\nCost: " + getCost();
		return s;
	}
	
	public void play() throws PlayerException {
		if (this.getLength() > 0) {
			System.out.println("Playing DVD: " + this.getTitle());
			System.out.println("DVD length: " + this.getLength());
		} 
		else {
			throw new PlayerException("ERROR: DVD Length is non-positive");
		}
	}
}

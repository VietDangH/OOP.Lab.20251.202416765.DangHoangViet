public class DigitalVideoDisc extends Disc implements Playable {
	private static int nbDigitalVideoDiscs = 0;
	
	public DigitalVideoDisc(String title, String category, float cost, int length, String director) {
		super(title, category, cost, length, director);
		nbDigitalVideoDiscs++;
		setId(nbDigitalVideoDiscs);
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
	
	public void play() {
		System.out.println("Playing DVD: " + this.getTitle());
		System.out.println("DVD length: " + this.getLength());
	}
}

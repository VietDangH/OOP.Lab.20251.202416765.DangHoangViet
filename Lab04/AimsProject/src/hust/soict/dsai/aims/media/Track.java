package hust.soict.dsai.aims.media;

public class Track implements Playable {
	private String title;
	private int length;
	
	public Track(String title, int length) {
		this.title = title;
		this.length = length;
	}

	public String getTitle() {
		return title;
	}

	public int getLength() {
		return length;
	}
	
	@Override
	public boolean equals(Object obj) {
	    if (this == obj) return true;               
	    if (obj == null) return false;              
	    if (getClass() != obj.getClass()) return false; 

	    Track that = (Track) obj;
	    return this.title.equals(that.title) && this.length == that.length;
	}
	
	public void play() {
		System.out.println("Playing track: " + this.getTitle());
		System.out.println("Track length: " + this.getLength());
	}
}

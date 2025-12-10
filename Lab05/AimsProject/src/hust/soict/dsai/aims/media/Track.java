package hust.soict.dsai.aims.media;

import hust.soict.dsai.aims.exception.PlayerException;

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
	
	public void play() throws PlayerException {
		if (this.getLength() > 0) {
			System.out.println("Playing Track: " + this.getTitle());
			System.out.println("Track length: " + this.getLength());
		} 
		else {
			throw new PlayerException("ERROR: Track Length is non-positive");
		}
	}
}

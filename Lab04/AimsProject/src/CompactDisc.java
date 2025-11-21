import java.util.*;

public class CompactDisc extends Disc implements Playable {
	private String artist;
	private List<Track> tracks = new ArrayList<Track>();
	
	public CompactDisc(String title, String category, float cost, int length, String director, String artist) {
		super(title, category, cost, length, director);
		this.artist = artist;
	}

	public String getArtist() {
		return artist;
	}
	
	public void addTrack(Track track) {
		 if (!tracks.contains(track)) {
			 tracks.add(track);
			 System.out.println("The track has been added");
			 return;
		 }
		 System.out.println("The track is already in the tracks list");
	}
	
	public void removetrack(Track track) {
		if (tracks.contains(track)) {
			tracks.remove(track);
			System.out.println("The track has been removed.");
			return;
		}
		System.out.println("The track is not in the tracks list.");
	}
	
	@Override
	public int getLength() {
		int s = 0;
		for (Track i: tracks) {
			s += i.getLength();
		}
		return s;
	}
	
	@Override
	public String toString() {
		String s = "";
		s += "Title: " + getTitle();
		s += "\nCategory: " + getCategory();
		s += "\nArtist: " + getArtist();
		s += "\nDirector: " + getDirector();
		s += "\nLength: " + getLength();
		s += "\nCost: " + getCost();
		s += "\nTracks: " + tracks;
		return s;
	}
	
	public void play() {
		for (Track i: tracks) {
			i.play();
		}
	}
}

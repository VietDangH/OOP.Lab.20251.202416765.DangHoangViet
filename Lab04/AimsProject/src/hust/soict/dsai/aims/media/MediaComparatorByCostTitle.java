package hust.soict.dsai.aims.media;

import java.util.Comparator;

public class MediaComparatorByCostTitle implements Comparator<Media>{

	public MediaComparatorByCostTitle() {
		// TODO Auto-generated constructor stub
	}
	
	public int compare(Media o1, Media o2) {
        return Comparator
                .comparing(Media::getCost)
                .thenComparing(Media::getTitle, String.CASE_INSENSITIVE_ORDER)
                .compare(o1, o2);
    }
}

package hust.soict.dsai.aims.media;

import java.util.*;

public class MediaComparatorByTitleCost implements Comparator<Media>{

    public MediaComparatorByTitleCost() {
    
    }

    public int compare(Media o1, Media o2) {
        return Comparator
                .comparing(Media::getTitle, String.CASE_INSENSITIVE_ORDER)
                .thenComparing(Media::getCost)
                .compare(o1, o2);
    }
}

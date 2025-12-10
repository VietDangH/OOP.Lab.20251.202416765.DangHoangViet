package hust.soict.dsai.aims.media;

import java.util.*;

public abstract class Media {
	private int id; 
	private String title;
	private String category;
	private float cost;
	public static final Comparator<Media> COMPARE_BY_TITLE_COST = 
			new MediaComparatorByTitleCost();
	public static final Comparator<Media> COMPARE_BY_COST_TITLE = 
			new MediaComparatorByCostTitle();
	
	public Media (String title, String category, float cost) {
		this.title = title;
		this.category = category;
		this.cost = cost;
	}
	
	public int getId() {
		return id;
	}

	public String getTitle() {
		return title;
	}

	public String getCategory() {
		return category;
	}

	public float getCost() {
		return cost;
	}
	
	@Override
	public boolean equals(Object obj) {
	    if (this == obj) return true;               
	    if (obj == null) return false;              

	    if (getClass() != obj.getClass()) return false;

	    Media that = (Media) obj;

	    if (this.title == null || that.title == null) return false;

	    return this.title.equalsIgnoreCase(that.title);
	}

	
	public boolean isMatch(String title) {
		return getTitle().equalsIgnoreCase(title);
	}

	public boolean isMatch(int id) {
		return getId() == id;
	}

}

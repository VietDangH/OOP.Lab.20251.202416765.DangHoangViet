package hust.soict.dsai.aims.media;

import java.util.Comparator;

public abstract class Media {
	private int id; 
	private String title;
	private String category;
	private float cost;
	private static final Comparator<Media> COMPARE_BY_TITE_COST = 
			new MediaComparatorByTitleCost();
	private static final Comparator<Media> COMPARE_BY_COST_TITLE = 
			new MediaComparatorByCostTitle();
	
	public Media (String title, String category, float cost) {
		this.title = title;
		this.category = category;
		this.cost = cost;
	}
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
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
	    return this.title.equals(that.title);
	}
	
	public boolean isMatch(String title) {
		return getTitle().equalsIgnoreCase(title);
	}

	public boolean isMatch(int id) {
		return getId() == id;
	}

}

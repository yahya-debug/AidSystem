package Yahya_1242481;

public class FoodPackage extends AidItem {
	
	public FoodPackage(long code, String description) {
		super(code, description);
	}

	@Override
	public String getCategory() {
		return "FoodPackage";
	}
	
}

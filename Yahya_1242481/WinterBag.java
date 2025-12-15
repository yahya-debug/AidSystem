package Yahya_1242481;

public class WinterBag extends AidItem {

	public WinterBag(long code, String description) {
		super(code, description);
	}

	@Override
	String getCategory() {
		return "WinterBag";
	}
}

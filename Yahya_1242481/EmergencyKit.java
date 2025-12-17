package Yahya_1242481;

public class EmergencyKit extends AidItem {
	
	public EmergencyKit(long code, String description) {
		super(code, description);
	}

	@Override
	public String getCategory() {
		return "EmergencyKit";
	}
	
}

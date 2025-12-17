package Yahya_1242481;

public class MedicalKit extends AidItem {

	public MedicalKit(long code, String description) {
		super(code, description);
	}

	@Override
	public String getCategory() {
		return "MedicalKit";
	}
}

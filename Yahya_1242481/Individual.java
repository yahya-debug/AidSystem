package Yahya_1242481;

public class Individual extends Beneficiary {
	private String status;

	
	public Individual(long id, String name, String city, String status) {
		super(id, name, city);
		if (status == null || status.isBlank()) throw new IllegalArgumentException("Individual status should be entered");
		this.status = status;
	}
	@Override
	public int compareTo(Beneficiary o) {
		if (this.status.compareTo(((Individual)o).status) > 0) return 1;
		else if (this.status.compareTo(((Individual)o).status) < 0) return -1;
		else return 0;
	}
	@Override
	public String getType() {
		return "Individual";
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return super.toString()+","+status;
	}

    public String getStatus() {
        return status;
    }
}

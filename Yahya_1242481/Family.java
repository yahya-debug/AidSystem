package Yahya_1242481;

public class Family extends Beneficiary {
	private int membersCount;

    public int getMembersCount() {
        return membersCount;
    }

    public Family(long id, String name, String city, int membersCount) {
		super(id, name, city);
		if (membersCount <= 0) throw new IllegalArgumentException("No members count less than or equal zero");
		this.membersCount = membersCount;
	}
	@Override
	public String getType() {
		return "Family";
	}
	@Override
	public int compareTo(Beneficiary o) {
		if (this.membersCount > ((Family)o).membersCount) return 1;
		else if (this.membersCount < ((Family)o).membersCount) return -1;
		else return 0;
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return super.toString() + "," + membersCount;
	}
}

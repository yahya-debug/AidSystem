package Yahya_1242481;

import java.io.Serializable;
import java.util.GregorianCalendar;

public class DistributionEvent implements Serializable {
	private AidItem item;
	private Beneficiary beneficiary;
	private GregorianCalendar date;
	public DistributionEvent(AidItem item, Beneficiary beneficiary, GregorianCalendar date) {
		setItem(item);
		setBeneficiary(beneficiary);
		setDate(date);
	}
	public AidItem getItem() {
		return item;
	}
	public void setItem(AidItem item) {
		this.item = item;
	}
	public Beneficiary getBeneficiary() {
		return beneficiary;
	}
	public void setBeneficiary(Beneficiary beneficiary) {
		this.beneficiary = beneficiary;
	}
	public GregorianCalendar getDate() {
		return date;
	}
	public void setDate(GregorianCalendar date) {
		this.date = date;
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "Item:"+item.toString()+","+"Beneficiary:"+beneficiary.toString()+","+"Date:"+date.get(GregorianCalendar.YEAR)+","+date.get(GregorianCalendar.MONTH) + 1+","+date.get(GregorianCalendar.DAY_OF_MONTH);
	}
}

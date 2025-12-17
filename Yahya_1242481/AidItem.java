package Yahya_1242481;

import java.io.Serializable;

public abstract class AidItem implements Serializable {
	private long code;
	private String description;
	public abstract String getCategory();
	public AidItem(long code, String description) {
		setCode(code);
		setDescription(description);
	}
	public long getCode() {
		return code;
	}
	public void setCode(long code) {
		this.code = code;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	@Override
	public boolean equals(Object obj) {
		if (!(obj instanceof AidItem)) return false;
		return ((AidItem)obj).getCode() == this.getCode();
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return getCategory()+","+code+","+description;
	}
}

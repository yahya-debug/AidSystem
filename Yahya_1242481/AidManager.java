package Yahya_1242481;

import javafx.beans.Observable;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.io.*;
import java.util.*;

public class AidManager implements FileOperations, Serializable {
	// Cities List
	private final String[] CL = {"Gaza","Rafah","Khan Younis","Jerusalem","Jenin","Tulkarm","Hebron","Ramallah","Nablus","Jabalia"};
	// Beneficiary array list --- Stores beneficiaries date
	private ObservableList<Beneficiary> B = FXCollections.observableArrayList();
	// Aid items array list --- Stores aid items data
	private ObservableList<AidItem> AI = FXCollections.observableArrayList();
	// Distribution events array list --- Stores distribution events data
	private ObservableList<DistributionEvent> D = FXCollections.observableArrayList();
	
	// Beneficiary methods == methods on B
	public void addBeneficiary(Beneficiary b) throws DuplicateRegistrationException, CityNotServedException {
		// sc = served city
		boolean sc = false;
		for (String s:CL)
			if (b.getCity().equalsIgnoreCase(s))
				sc = true;
		if (!sc) throw new CityNotServedException("City is not served");
		// check if bi(item in Beneficiary list) == b (added beneficiary)
		for (Beneficiary bi:B)
			if (bi.equals(b)) 
				throw new DuplicateRegistrationException("Benficiary exists");
		B.add(b);
	}
	public void editBeneficiary(Beneficiary b) throws CityNotServedException {
		// sc = served city
		boolean sc = false;
		for (String s:CL)
			if (b.getCity().equalsIgnoreCase(s))
				sc = true;
		if (!sc) throw new CityNotServedException("City is not served");
		for (Beneficiary bi:B)
			if (bi.equals(b))
				bi = b;
	}
	public Beneficiary findBeneficiary(long id) {
		// bi -> element in Beneficiary array list
		for (Beneficiary bi:B)
			if (bi.getId() == id)
				return bi;
		return null;
	}
	// Items methods == methods on AI
	public void addItem(AidItem ai) throws DuplicateRegistrationException {
		for (AidItem i:AI)
			if (i.equals(ai))
				throw new DuplicateRegistrationException("Item exists");
		AI.add(ai);
	}
	public void editItem(AidItem ai) {
		// i -> element in Aid Items array list
		for (AidItem i:AI)
			if (i.equals(ai))
				i = ai;
	}
	public AidItem findAidItem(long code) {
		for (AidItem i:AI)
			if (i.getCode() == code)
				return i;
		return null;
	}
	public void addDistributionEvent(long ic /*item code*/, long id, GregorianCalendar date) throws ItemNotFoundException {
		if (findAidItem(ic) == null || findBeneficiary(id) == null)
            throw new ItemNotFoundException("Item not fond");
		D.add(new DistributionEvent(findAidItem(ic), findBeneficiary(id), date));
	}
	
	// Number of families served in specific city
	public int NoF_City(String city) throws CityNotServedException {
        // sc = served city
        boolean sc = false;
        for (String s:CL)
            if (city.equalsIgnoreCase(s))
                sc = true;
        if (!sc) throw new CityNotServedException("City is not served");
		// SF -> Served Families
		// Store in array instead of just counting to avoid recounting the same served family
		ArrayList<Long> SF = new ArrayList<>();
		for (DistributionEvent de:D) {
			Beneficiary ben = de.getBeneficiary();
			if (ben instanceof Family && ben.getCity().equalsIgnoreCase(city))
				if (!SF.contains(ben.getId()))
					SF.add(ben.getId());
		}
		// Size of Served Family array list will represent the distinct count of served families
		return ((int)SF.size());
	}
	// Count distributed Items by Category
	public ArrayList<String> CI_Category() {
		long f /*foodPackage*/ = 0, m /*medKit*/ = 0, w /*winter*/ = 0, e /*emergencyKit*/ = 0;
		for (DistributionEvent de:D)
			switch (de.getItem().getCategory()) {
				case "FoodPackage":
					f++;
					break;
				case "MedicalKit":
					m++;
					break;
				case "WinterBag":
					w++;
					break;
				case "EmergencyKit":
					e++;
					break;
			}
		ArrayList<String> ItemsCount = new ArrayList<String>(Arrays.asList("FoodPackage -> " + f, "MedicalKit -> " + m, "WinterBag -> " + w, "EmergencyKit -> " + e));
		return ItemsCount;
	}
	// Beneficiaries served between two given dates
	public ObservableList<Beneficiary> BS_D(GregorianCalendar s /*start*/, GregorianCalendar e /*end*/) {
		// Create result array list which stores the beneficiaries;
		ObservableList<Beneficiary> res = FXCollections.observableArrayList();
		for (DistributionEvent de:D) {
			// date of served beneficiary
			GregorianCalendar date = de.getDate();
			// Beneficiary
			Beneficiary be = de.getBeneficiary();
			if (!date.before(s) && !date.after(e)) {
				// avoid duplicates
                boolean bool = true;
				for (Beneficiary b:res)
					if (b.equals(be))
						bool = false;
                if (bool)
                    res.add(be);
			}
		}
        System.out.println(D);
		return res;
	}
	// Most Served City
	public String MSC() {
		// Store Served Cities
		ArrayList<String> C = new ArrayList<String>();
		// count for each City
		ArrayList<Integer> Co = new ArrayList<Integer>();
		for (DistributionEvent de:D) {
			// city name and position in C if exists
			String CName = de.getBeneficiary().getCity();
			int p = C.indexOf(CName);
			// if city already exists and stored before just add one to it's counter in Co. Otherwise add a new record for it
			if (p == -1) {
				C.add(CName);
				Co.add(1);
			} else Co.set(p, Co.get(p)+1);
		}
		// find maximum counter index and then output the name at the same position in Cities List
		int mxp = -1, mx = 0;
		for (int i = 0; i < Co.size(); i++) {
			if (Co.get(i) > mx) {
				mx = Co.get(i);
				mxp = i;
			}
		}
		return (mxp == -1 ? "":C.get(mxp));
	}
	// getters --> get all (Beneficiaries, Aid Items, Distribution Events)
	public ObservableList getB() {
		return B;
	}
	public ObservableList getAI() {
		return AI;
	}
	public ObservableList getD() {
		return D;
	}
	@Override
	public void SaveTXT() throws IOException {
		// TODO Auto-generated method stub
		try (PrintWriter outF = new PrintWriter("file.txt")) {
			outF.println("Beneficiaries");
			for (Beneficiary b:B)
				outF.println(b.toString());
			outF.println("AidItems");
			for (AidItem a:AI)
				outF.println(a.toString());
			outF.println("DitributionEvents");
			for (DistributionEvent d:D)
				outF.println(d.toString());
		}
	}
	@Override
	public void LoadTXT() throws IOException, ClassNotFoundException, DuplicateRegistrationException, CityNotServedException, NumberFormatException, ItemNotFoundException {
		// TODO Auto-generated method stub
		try (Scanner fs = new Scanner(new File("file.txt"))) {
			// booleans represents the current data we are reading to determine where to store it.
			// first we read beneficiaries (we store data like this so we read the same way and order).
			boolean ben = true, aid = false, dist = false;
			while (fs.hasNextLine()) {
				String line = fs.nextLine();
				if (line.trim().equalsIgnoreCase("Beneficiaries")) {
					ben = true;
					aid = false;
					dist = false;
					continue;
				}
				if (line.trim().equalsIgnoreCase("AidItems")) {
					ben = false;
					aid = true;
					dist = false;
					continue;
				}
				if (line.trim().equalsIgnoreCase("DitributionEvents")) {
					ben = false;
					aid = false;
					dist = true;
					continue;
				}
				String[] sep_line = line.trim().split(",");
				if (ben) {
					if (sep_line[0].equalsIgnoreCase("Family"))
						addBeneficiary(new Family(Long.parseLong(sep_line[1]), sep_line[2], sep_line[3], Integer.parseInt(sep_line[4])));
					else addBeneficiary(new Individual(Long.parseLong(sep_line[1]), sep_line[2], sep_line[3], sep_line[4]));
				} else if (aid) {
					if (sep_line[0].equalsIgnoreCase("FoodPackage"))
						addItem(new FoodPackage(Long.parseLong(sep_line[1]), sep_line[2]));
					else if (sep_line[0].equalsIgnoreCase("MedicalKit"))
						addItem(new MedicalKit(Long.parseLong(sep_line[1]), sep_line[2]));
					else if (sep_line[0].equalsIgnoreCase("WinterBag"))
						addItem(new WinterBag(Long.parseLong(sep_line[1]), sep_line[2]));
					else if (sep_line[0].equalsIgnoreCase("EmergencyKit"))
						addItem(new EmergencyKit(Long.parseLong(sep_line[1]), sep_line[2]));
				} else if (dist) {
					addDistributionEvent(Long.parseLong(sep_line[1]), Long.parseLong(sep_line[4]), new GregorianCalendar(Integer.parseInt(sep_line[8].split(":")[1]), Integer.parseInt(sep_line[9])-1, Integer.parseInt(sep_line[10])));
				}
			}
		}
	}
	@Override
	public void SaveB() throws IOException {
		// TODO Auto-generated method stub
		try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("file.bin"))) {
            out.writeObject(new ArrayList<>(B));
            out.writeObject(new ArrayList<>(AI));
            out.writeObject(new ArrayList<>(D));
        }
	}
	@Override
	public void LoadB() throws IOException, ClassNotFoundException {
		// TODO Auto-generated method stub
		try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("file.bin"))) {
            B = FXCollections.observableArrayList((ArrayList<Beneficiary>)in.readObject());
            AI = FXCollections.observableArrayList((ArrayList<AidItem>)in.readObject());
            D = FXCollections.observableArrayList((ArrayList<DistributionEvent>)in.readObject());
        }
	}
}

package Yahya_1242481;

import java.io.IOException;

public interface FileOperations {
	void SaveTXT() throws IOException;
	void LoadTXT() throws IOException, ClassNotFoundException, DuplicateRegistrationException, CityNotServedException, NumberFormatException, ItemNotFoundException;
	void SaveB() throws IOException;
	void LoadB() throws IOException, ClassNotFoundException;
}

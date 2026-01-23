package utilities;

import org.testng.annotations.DataProvider;

public class DataProvdersForLogin {

	@DataProvider(name="invalidUsers")
	public Object[][] getInvalidUsers() {
	    return new Object[][] {
	        {"invalid1@gmail.com", "wrongpass1"},
	        {"invalid2@gmail.com", "wrongpass2"}
	    };
	}

	
	
}

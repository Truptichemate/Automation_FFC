package utils;

import org.testng.annotations.DataProvider;

public class TestDataProvider {

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return new Object[][] {
                {"sudarshanchemate414141@gmail.com", "Dada@414141"}
        };
    }

    @DataProvider(name = "customerData")
    public Object[][] getCustomerData() {
        return new Object[][] {
                {"Customer A", "customerA@test.com"},
                {"Customer B", "customerB@test.com"}
        };
    }
}

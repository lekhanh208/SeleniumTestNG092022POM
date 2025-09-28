package anhtester.com.pages.customers;

import org.openqa.selenium.WebDriver;

public class AddCustomerGroupDialog extends AddCustomerPage {
    private WebDriver driver;
    public AddCustomerGroupDialog(WebDriver _driver){
        super(_driver);
        _driver = driver;
    }
}

package anhtester.com.pages;

import anhtester.com.keywords.WebUI;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.*;

import java.util.List;

public class LoginPageFactory {

    private String PAGE_URL = "https://crm.anhtester.com/admin/authentication";
    private String PAGE_TEXT = "";

    //Khai báo Object - là đối tượng WebElement
//    @FindBy(xpath = "//input[@id='email']")
//    private WebElement inputEmail;

    @FindAll({@FindBy(id = "email"), @FindBy(xpath = "//input[@type='email']")})
    private WebElement inputEmail;

    @FindBy(xpath = "//input[@id='password']")
    private WebElement inputPassword;

    @FindBy(xpath = "//button")
    private WebElement buttonLogin;

    @FindBy(xpath = "//h1")
    private WebElement headerPage;

    @FindBys(@FindBy(xpath = "//aside[@id = 'menu']/ul/li"))
    private List<WebElement> menu;

    //Khai báo hàm xây dựng
    private WebDriver driver;
    public LoginPageFactory(WebDriver _driver){
        driver = _driver;
        //Gọi hàm initElements của class PageFactory để khởi tạo các WebElement bên trên
        PageFactory.initElements(driver, this); //khởi tạo element này với đường truyền driver của các element trong chính class này
    }

    //Viết các hàm xử lý

    public void clickonMenuByName(String menuName) {
        By menu = By.xpath("//span[normalize-space()='" + menuName + "']");
        driver.findElement(menu).click();
    }

    public void enterEmail(String email) {
        inputEmail.sendKeys(email);
    }

    public void enterPassword(String password) {
        inputPassword.sendKeys(password);
    }

    public void clickOnLoginButton() {
        buttonLogin.click();
    }

    public void login(String email, String password){
        driver.get(PAGE_URL);
        //Khi nào chỉ cần dùng 1 lần thì dùng Factory, dùng nhiều lần thì khai báo hàm trung gian
//        inputEmail.sendKeys(email);
//        inputPassword.sendKeys(password);
//        buttonLogin.click();
        enterEmail(email);
        enterPassword(password);
        clickOnLoginButton();

        WebUI.sleep(2);
        //Kierem tra @Findbys => List WebElement
        for( int i = 0; i< menu.size(); i++){
            System.out.println(menu.get(i).getText());
        }
    }
//Lý do ko dùng Page Factory:
    //Khó mang đối tượng WebElement vào cá hàm Waits của Selenium
    //Khó truyefn giá trị locator vào các Locator tùy biến
    //Không để dưới dạng By để bỏ vào các hàm
    //Đã là WebElement thì không có cách nào chuyển về By
    //Mot số hàm chỉ có thể dùng By

}

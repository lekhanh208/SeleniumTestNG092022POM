package anhtester.com.testcases;

import anhtester.com.common.BaseTest;
import anhtester.com.pages.LoginPage;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    //Khai báo trên đây để tránh duplicate code
    //Để chung để các test case xài chung
    //Biến toàn cục
    LoginPage loginPage;

    @Test
    public void LoginTestSuccess() {
        //Khởi tạo đối tượng từ BaseTest
        //Truyền driver từ BaseTest
        loginPage = new LoginPage(driver);

        //Gọi hàm login từlLoginPage để dùng
        loginPage.login("admin@example.com", "123456");
    }

    @Test
    public void LoginTestInvalidEmail() {
        loginPage = new LoginPage(driver);

        loginPage.loginInvalidEmail("admin@example.com123", "123456");
    }
}

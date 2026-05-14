package org.example.pages;
import com.microsoft.playwright.Page;
import org.example.base.BasePage;

public class LoginPage extends BasePage {
    private static final String Email    = "//label[normalize-space(.)='Địa chỉ email']/following-sibling::div/input";
    private static final String Password = "//label[normalize-space(.)='Mật khẩu']/following-sibling::div/input";
    private static final String SignIn   = "//button[@type='submit']";
    private static final String LogOut     = "//button/div[text()='Đăng xuất']";
    private static final String Setting   = "//button[@aria-label='Cài đặt']";

    public LoginPage(Page page) {
        super(page);
    }

    public void login(String email, String password) {
        fill(Email,email);
        fill(Password,password);
        click(SignIn);
        page.waitForLoadState();
    }
    public void logout(){
        click(Setting);
        click(LogOut);
    }
    public boolean isOnHomePage(){
        return page.locator("//a/div[text()='Trang chủ']").isVisible();
    }
}

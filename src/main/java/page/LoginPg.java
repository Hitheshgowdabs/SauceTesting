package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPg {
	
		WebDriver driver;

		public LoginPg(WebDriver driver) {
			this.driver = driver;
			PageFactory.initElements(driver, this);
		}

		@FindBy(id="user-name")
		WebElement username;

		@FindBy(id="password")
		WebElement password;

		@FindBy(id="login-button")
		WebElement loginBtn;

		public void enterUsername(String un) {
			username.sendKeys(un);
		}

		public void enterPassword(String pwd) {
			password.sendKeys(pwd);
		}

		public void clickLogin() {
			loginBtn.click();
		}

		public void clearUsername() {
			username.clear();
		}

		public void clearPassword() {
			password.clear();
		}

		public String getTitle() {
			return driver.getTitle();
		}
}

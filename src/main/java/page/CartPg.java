package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPg {

		WebDriver driver;

		public CartPg(WebDriver driver) {
			this.driver = driver;
			PageFactory.initElements(driver, this);
		}

		@FindBy(id="checkout")
		WebElement checkoutBtn;

		@FindBy(id="continue-shopping")
		WebElement continueShopping;

		@FindBy(className="title")
		WebElement cartTitle;

		public void clickCheckout() {
			checkoutBtn.click();
		}

		public void clickContinueShopping() {
			continueShopping.click();
		}

		public String getCartTitle() {
			return cartTitle.getText();
		}

		public String getCartURL() {
			return driver.getCurrentUrl();
		}

		public String getTitle() {
			return driver.getTitle();
		}
}



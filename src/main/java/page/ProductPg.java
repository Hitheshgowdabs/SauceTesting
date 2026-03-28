package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPg {

		WebDriver driver;

		public ProductPg(WebDriver driver) {
			this.driver = driver;
			PageFactory.initElements(driver, this);
		}

		@FindBy(id="add-to-cart-sauce-labs-backpack")
		WebElement backpack;

		@FindBy(id="add-to-cart-sauce-labs-bike-light")
		WebElement bikeLight;

		@FindBy(className="shopping_cart_link")
		WebElement cartIcon;

		public void addBackpack() {
			backpack.click();
		}

		public void addBikeLight() {
			bikeLight.click();
		}

		public void clickCart() {
			cartIcon.click();
		}

		public boolean isCartVisible() {
			return cartIcon.isDisplayed();
		}

		public String getCurrentURL() {
			return driver.getCurrentUrl();
		}

		public String getTitle() {
			return driver.getTitle();
		}

		public String getPageSource() {
			return driver.getPageSource();
		}

}

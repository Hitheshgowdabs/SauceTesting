package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPg {


		WebDriver driver;

		public CheckoutPg(WebDriver driver) {
			this.driver = driver;
			PageFactory.initElements(driver, this);
		}

		@FindBy(id="first-name")
		WebElement firstName;

		@FindBy(id="last-name")
		WebElement lastName;

		@FindBy(id="postal-code")
		WebElement postalCode;

		@FindBy(id="continue")
		WebElement continueBtn;

		@FindBy(id="finish")
		WebElement finishBtn;

		@FindBy(className="complete-header")
		WebElement orderMessage;

		public void enterFirstName(String fn) {
			firstName.sendKeys(fn);
		}

		public void enterLastName(String ln) {
			lastName.sendKeys(ln);
		}

		public void enterPostalCode(String pc) {
			postalCode.sendKeys(pc);
		}

		public void clickContinue() {
			continueBtn.click();
		}

		public void clickFinish() {
			finishBtn.click();
		}

		public String getOrderMessage() {
			return orderMessage.getText();
		}

}

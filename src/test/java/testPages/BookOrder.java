package testPages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import page.LoginPg;
import page.ProductPg;
import page.CartPg;
import page.CheckoutPg;

public class BookOrder {

		WebDriver driver;

		LoginPg login;
		ProductPg product;
		CartPg cart;
		CheckoutPg checkout;

		@BeforeMethod
		void setUp() {

			ChromeOptions options = new ChromeOptions();
			options.addArguments("--headless=new");

			driver = new ChromeDriver(options);
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

			driver.get("https://www.saucedemo.com");

			login = new LoginPg(driver);
			product = new ProductPg(driver);
			cart = new CartPg(driver);
			checkout = new CheckoutPg(driver);
		}

		@Test
		void completeOrder() {

			login.enterUsername("standard_user");
			login.enterPassword("secret_sauce");
			login.clickLogin();

			product.addBackpack();
			product.addBikeLight();
			product.clickCart();

			cart.clickCheckout();

			checkout.enterFirstName("Hithesh");
			checkout.enterLastName("Gowda");
			checkout.enterPostalCode("560001");

			checkout.clickContinue();
			checkout.clickFinish();

			System.out.println("Order Status: " + checkout.getOrderMessage());
		}
		
		@Test
		void completeOrder1() {

			login.enterUsername("standard_user");
			login.enterPassword("secret_sauce");
			login.clickLogin();

			product.addBackpack();
			product.addBikeLight();
			product.clickCart();

			cart.clickCheckout();

			checkout.enterFirstName("Shantha");
			checkout.enterLastName("Kumara");
			checkout.enterPostalCode("560001");

			checkout.clickContinue();
			checkout.clickFinish();

			System.out.println("Order Status: " + checkout.getOrderMessage());
		}

		@AfterMethod
		void tearDown() {

			if(driver != null) {
				driver.quit();
			}
		}

}

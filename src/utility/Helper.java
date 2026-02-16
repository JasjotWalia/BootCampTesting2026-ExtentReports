package utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Helper {

	public static WebDriver startBrowser(String browser) {
		WebDriver driver = null;
		
		if (browser.equalsIgnoreCase("Chrome") || browser.equalsIgnoreCase("GC")
				|| browser.equalsIgnoreCase("Google Chrome")) {
			driver = new ChromeDriver();
			driver.manage().window().maximize();
		} else if (browser.equalsIgnoreCase("FF") || browser.equalsIgnoreCase("FireFox")
				|| browser.equalsIgnoreCase("Mozilla")) {
			driver = new FirefoxDriver();
			driver.manage().window().maximize();
		} else if (browser.equalsIgnoreCase("Edge") || browser.equalsIgnoreCase("Microsoft Edge")
				|| browser.equalsIgnoreCase("EG")) {
			driver = new EdgeDriver();
			driver.manage().window().maximize();
		} else {
			System.out.println("No such browser exists!!");
		}
		return driver;
		
	}
	public static void closeBrowser(WebDriver driver) {
		driver.quit();
	}

}

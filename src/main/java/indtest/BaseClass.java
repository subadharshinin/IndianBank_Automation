package indtest;

import org.openqa.selenium.io.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.io.File;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.devtools.v141.filesystem.model.File;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.TakesScreenshot;

public class BaseClass {
	// global variables
	static WebDriver driver;
	static Actions a;
	
	// method for browser launching
		public static void browserLaunch() {
		WebDriverManager.edgedriver().setup();
	 driver=new EdgeDriver();}
	
	// method for url launch
	public static void urlLaunch(String url) {
		driver.get(url);
	}
	// method for maximize
		public static void maximixe() {
			driver.manage().window().maximize();
		}
		
		//method for find elements
		public static void findid(String a, String b) {
		WebElement name=driver.findElement(By.id(a));
name.sendKeys(b);			
		}
		
		// method for clicking the elements
		public static void clickable(WebElement c) {
			a=new Actions(driver);
			a.click(c).perform();
		}
		
//		// for window handling
		public static void windows() {
			Set<String> handles = driver.getWindowHandles();//all tabs
			//List<String> l=new ArrayList <>();
			
			for (String handle : handles) {
				driver.switchTo().window(handle);
			}		
		}
		
//		public static void switchToWindowByUrl(String partialUrl) {
//		    for (String handle : driver.getWindowHandles()) {
//		        driver.switchTo().window(handle);
//		        if (driver.getCurrentUrl().contains(partialUrl)) {
//		            break;
//		        }
//		    }
		//}
		
		// explicit wait
		public static WebElement waitExplicit(By locator, int seconds) {
		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
		    return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		}
		
		// method for quit
		public static void quiting() {
			driver.quit();
		}
		
		// for static wait thread.sleep
		public static void waiting(int sec) throws InterruptedException {
			Thread.sleep(sec);
		}
		
		// method for take screenshot
		public static void takeScreenshots( WebDriver driver,String filepath) {
		TakesScreenshot ts = (TakesScreenshot) driver;
		java.io.File filesrc=ts.getScreenshotAs(OutputType.FILE);
		File dest=new File(filepath);
		try {
		FileUtils.copyFile(filesrc,dest);
        System.out.println("Screenshot saved to: " + dest.getAbsolutePath());}
			catch(Exception e) {
	            System.err.println("Failed to save screenshot: " + e.getMessage());}

			}}
		
		
		



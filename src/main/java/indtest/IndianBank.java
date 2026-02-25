package indtest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class IndianBank extends BaseClass{
	
public static void main(String[] args) throws InterruptedException {
	browserLaunch();
	urlLaunch("https://indianbank.bank.in/search/");
	maximixe();
	
//	WebElement sea=driver.findElement(By.className("login_text"));
//	BaseClass.clickable(sea);
	
// waits invoking
	//BaseClass.waiting(5000);
	
	// windows handle
	//BaseClass.windows();
	//BaseClass.switchToWindowByUrl("startIB.jsp");
	
	//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	IndianHome ib=new IndianHome();
BaseClass.waitExplicit(By.xpath("//form[@class='search-form']//input"), 10);	
ib.getSearch("online services");

	
	// takescreenshot method
	//BaseClass.takeScreenshots(driver,"D:\\suba\\My Projects\\indianbanktest\\src\\main\\java\\screenshots"+
	//"/indianbanktest/src/main/java/screenshots//home.png");
	
	waiting(10000);
	 
	quiting();

}}

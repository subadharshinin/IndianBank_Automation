package indtest;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class IndianHome extends BaseClass{

	public IndianHome(){//constructor 
		//avoid null pointer exception while the access available to all elements.
		PageFactory.initElements(driver, this);
	}
	
	 // Search input box
    @FindBy(xpath = "//form[@class='search-form']//input")
    private WebElement searchInput;

    // Method to search text
    public void getSearch(String text) {
        searchInput.clear();
        searchInput.sendKeys(text);
        searchInput.sendKeys(Keys.ENTER);
    }
}
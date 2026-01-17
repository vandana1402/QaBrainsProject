package page;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class QaBrainCart {
WebDriver driver;
@FindBy(xpath="//*[@id ='ecommerce-header']/div/div/div/span")
WebElement cartbut1;
@FindBy(xpath="//div[@id=\"cart\"]/div/div/div[2]/div/button[2]")
WebElement quantbut;
@FindBy(xpath="//*[@id=\"cart\"]/div[2]/button[1]/span")
WebElement continuesh;
@FindBy(xpath="//div[@id=\"product-sort\"]/following-sibling::div/div[3]/a/following-sibling::div/button")
WebElement addcartpro ;
@FindBy(xpath="//*[@id=\"ecommerce-header\"]/div/div/div/span")
WebElement cartbut2;
@FindBy(xpath="//*[@id=\"cart\"]/div[1]/div[2]/div[1]/div[2]/button")
WebElement remove;
@FindBy(xpath="//div[@role=\"dialog\"]")
WebElement popup;
@FindBy(xpath="//div[@role=\"dialog\"]/div[2]/button[2]")
WebElement removebutton;

public QaBrainCart(WebDriver driver)
{
	this.driver=driver;
	PageFactory.initElements(driver,this);
}
public void cartclick1()
{
	
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	wait.until(ExpectedConditions.elementToBeClickable(cartbut1));
	cartbut1.click();
}
public void quantity()
{
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	wait.until(ExpectedConditions.elementToBeClickable(quantbut));
	quantbut.click();
}
public void continueshopping()
{
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	wait.until(ExpectedConditions.elementToBeClickable(continuesh));
	continuesh.click();
}
public void productadd()
{
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	wait.until(ExpectedConditions.elementToBeClickable(addcartpro));
	addcartpro.click();
}
public void cartbutton2()
{
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	wait.until(ExpectedConditions.elementToBeClickable(cartbut2));
	cartbut2.click();
}
public void removebut()
{
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	wait.until(ExpectedConditions.elementToBeClickable(remove));
	remove.click();
	
}
public Boolean popups()
{
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	wait.until(ExpectedConditions.elementToBeClickable(popup));
	return popup.isDisplayed();

}
public void removeoption()
{
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	wait.until(ExpectedConditions.elementToBeClickable(removebutton));
	removebutton.click();
}
}



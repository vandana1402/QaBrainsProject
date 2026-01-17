package page;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class QaBrainCheckout {
WebDriver driver;
@FindBy(xpath="//*[@id ='ecommerce-header']/div/div/div/span")
WebElement cartbutt;
@FindBy (xpath="//*[@id=\"cart\"]/div[2]/button[2]")
WebElement checkout;
@FindBy (xpath="//div[@id=\"checkout-info\"]/div/div/label/following-sibling::input")
WebElement emaildef ;
@FindBy (xpath="//*[@id=\"checkout-info\"]/div[1]/div[2]/input")
WebElement firstn;
@FindBy (xpath="//*[@id=\"checkout-info\"]/div[1]/div[3]/input")
WebElement lastn;
@FindBy (xpath="//*[@id=\"checkout-info\"]/div[1]/div[4]/input")
WebElement zippin;
@FindBy (xpath="//*[@id=\"checkout-info\"]/div[2]/button[2]/span")
WebElement continued;
@FindBy (xpath="//span[@class=\"text-sm\"]")
WebElement canceled;
@FindBy(xpath="//div[@id=\"checkout-overview\"]/div[2]/div[3]/p[3]")
WebElement totala;
@FindBy (xpath="//div[@id=\"checkout-overview\"]/div[2]/div[2]/p")
WebElement shippinginf ;
@FindBy (xpath="//div[@id=\"checkout-overview\"]/div[3]/button[2]")
WebElement finish ;
@FindBy (xpath="//*[@id=\"checkout-complete\"]/div/h3")
WebElement confomess ;
@FindBy (xpath="//*[@id=\"checkout-complete\"]/button")
WebElement continuefinalb ;
@FindBy (xpath="//div[@class=\"container\"]/div/div/button")
WebElement profilepic ;
@FindBy (xpath="//*[@role=\"group\"]/following-sibling::button/div")
WebElement logout ;
@FindBy (xpath="//*[@role=\"dialog\"]")
WebElement logoutpop ;
@FindBy (xpath="//div[@role=\"dialog\"]/div[2]/button[2]")
WebElement logoutaccept ;

public QaBrainCheckout(WebDriver driver) {
	this.driver = driver;
	PageFactory.initElements(driver, this);
}
public void cartoption()
{
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
	wait.until(ExpectedConditions.elementToBeClickable(cartbutt));
		cartbutt.click();
}
public void checkoutclick()
{
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
wait.until(ExpectedConditions.elementToBeClickable(checkout));
	checkout.click();
}
public boolean defaultemail()
{
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
	wait.until(ExpectedConditions.visibilityOfAllElements(emaildef));
	return emaildef.isDisplayed();
}
public void name(String firstna,String lastna)
{
	
	firstn.clear();
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
	wait.until(ExpectedConditions.elementToBeClickable(firstn));
	firstn.sendKeys(firstna);
	lastn.clear();
	WebDriverWait wait1=new WebDriverWait(driver,Duration.ofSeconds(15));
	wait1.until(ExpectedConditions.elementToBeClickable(lastn));
	lastn.sendKeys(lastna);
}
public void zipcode()
{
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
	wait.until(ExpectedConditions.elementToBeClickable(zippin));
	zippin.clear();
	zippin.sendKeys("2589632");
}
public void continueop()
{
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
	wait.until(ExpectedConditions.elementToBeClickable(continued));
	continued.click();
}
public void cancel()
{
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
	wait.until(ExpectedConditions.elementToBeClickable(canceled));
	canceled.click();
}
public String totalamount()
{
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
	wait.until(ExpectedConditions.visibilityOf(totala));
	return totala.getText();
}
public String shippinginfor()
{
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
	wait.until(ExpectedConditions.visibilityOf(shippinginf));
	return shippinginf.getText();
}
public void finfishbut()
{
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
	wait.until(ExpectedConditions.elementToBeClickable(finish));
	finish.click();
}
public boolean conformpage()
{
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
	wait.until(ExpectedConditions.visibilityOf(confomess));
	return confomess.isDisplayed();
}
public void continuefinalbutt()
{
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
	wait.until(ExpectedConditions.elementToBeClickable(continuefinalb));
	continuefinalb.click();
}
public void profilelogo()
{
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
	wait.until(ExpectedConditions.elementToBeClickable(profilepic));
	profilepic.click();
	WebDriverWait wait2=new WebDriverWait(driver,Duration.ofSeconds(15));
	wait2.until(ExpectedConditions.elementToBeClickable(logout));
	logout.click();
}
public boolean logoutpopup()
{
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
	wait.until(ExpectedConditions.visibilityOf(logoutpop));
	return logoutpop.isDisplayed();
}
public void logoutoption() {
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
	wait.until(ExpectedConditions.elementToBeClickable(logoutaccept));
	logoutaccept.click();
}
}




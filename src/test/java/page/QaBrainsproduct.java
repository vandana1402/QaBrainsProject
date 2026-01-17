package page;

import java.awt.Desktop.Action;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class QaBrainsproduct {
	WebDriver driver;
	@FindBy(xpath = "//div[@id=\"product-sort\"]/following-sibling::DIV/DIV/following-sibling::div/span/following-sibling::a")
	WebElement pro1;
	@FindBy(xpath = "//div[@class=\"mb-4\"]/div/button/following-sibling::button")
	WebElement quantity;
	@FindBy(xpath = "//*[@class=\"add-cart\"]/button")
	WebElement addcart1;
	@FindBy(xpath = "//div[@class=\"py-4\"]/div/button")
	WebElement backto;
	@FindBy(xpath ="/html/body/div/div/div[2]/div[3]/a[1]")//html/body/div/div/div[2]/div[3]/a[1]")//div[@id=\"product-sort\"]/following-sibling::div/div/span/following-sibling::a")
	WebElement pro2;
	@FindBy(xpath = "//div[@class=\"add-cart\"]/button")
	WebElement addcart2;
	@FindBy(xpath = "/html/body/div/div/div/div/button")
	WebElement back;
	@FindBy(xpath = "/html/body/div/div/div[2]/div[3]/div/button")//div[@id=\"product-sort\"]/following-sibling::div/div/span/following-sibling::div/button")
	WebElement removecart;
	@FindBy(xpath = "//div[@class=\"ecommerce-layout\"]/following-sibling::section/ol/li/div/following-sibling::div/div")
	WebElement messagevisible;

	public QaBrainsproduct(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void product1() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"//div[@id='product-sort']/following-sibling::DIV/DIV/following-sibling::div/span/following-sibling::a")));

		pro1.click();

	}

	public void quantitybut() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//div[@class='mb-4']/div/button/following-sibling::button")));
		Actions a = new Actions(driver);
		a.doubleClick(quantity).perform();
	}

	public void addtocart1() {

		addcart1.click();

	}

	public void backpage() {
		backto.click();
	}

	public void product2() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(pro2));
		pro2.click();

	}

	public void addtocart2() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(addcart2));
		addcart2.click();
	
	}
	public void backclick()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(back));
		back.click();
	}
	public void remove()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(removecart));
		removecart.click();}
	public boolean messagerem()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(messagevisible));
		return messagevisible.isDisplayed();
		
	}


	
}
package page;

import java.time.Duration;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class QaBrainsHomepage {
	WebDriver driver;
	@FindBy(xpath = "//*[@id='ecommerce-header']/div/div/a/img")
	WebElement logo;
	@FindBy(xpath = "//div[@id=\"product-sort\"]/div/button")
	WebElement arrangeby;
	@FindBy(xpath = "//div[@data-slot=\"command-group\"]/div/div[3]")
	WebElement lowhigh;
	@FindBy(xpath = "//*[@id=\"ecommerce-header\"]/div/div/div/span")
	WebElement carticons;
	@FindBy(xpath = "//div[@class=\"container\"]/div/div/button")
	WebElement profilei;
	@FindBy(xpath = "//div[@id=\"product-sort\"]/following-sibling::div/div/a")
	WebElement productclick;
	@FindBy(xpath = "//div[@class=\"py-4\"]/div/button")
	WebElement backbutton;
	@FindBy(xpath = "//div[@id=\"product-sort\"]/following-sibling::div/div/span")
	WebElement wish;
	@FindBy(xpath = "//div[@class=\"ecommerce-layout\"]/following-sibling::section/ol/li/div/following-sibling::div/div")
	WebElement messagedisplay;
	@FindBy(tagName = "a")
	List<WebElement> linklist;

	public QaBrainsHomepage(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public String navigation()
	{
		return driver.getCurrentUrl();
	}

	public boolean logos()

	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.visibilityOf(logo));

		return logo.isDisplayed();
	}

	public void order() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(arrangeby));
		arrangeby.click();
	}

	public void lowtohigh() {
		lowhigh.click();
	}

	public boolean carticon() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.visibilityOf(carticons));
		return carticons.isDisplayed();
	}

	public boolean profileicon() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.visibilityOf(profilei));
		return profilei.isDisplayed();
	}

	public void product1() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//div[@id='product-sort']/following-sibling::div/div/a")));
		productclick.click();
	}

	public void backpage() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='py-4']/div/button")));
		backbutton.click();
	}

	public void wishlist() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//div[@id='product-sort']/following-sibling::div/div/span")));
		wish.click();
	}

	public boolean message() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.visibilityOf(messagedisplay));
		return messagedisplay.isDisplayed();
	}

	public int link() {
		return linklist.size();

	}
}
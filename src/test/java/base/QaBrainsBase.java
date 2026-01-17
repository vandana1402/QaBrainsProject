package base;

import java.lang.reflect.Method;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import page.QaBrainCart;
import page.QaBrainCheckout;
import page.QaBrainsHomepage;
import page.QaBrainsLogin;
import page.QaBrainsproduct;

public class QaBrainsBase {
	public static ExtentSparkReporter reporter;
	public static ExtentTest test;
	public static ExtentReports extent;
	public static WebDriver driver;

	public QaBrainsLogin lo;
	public QaBrainsHomepage ho;
	public QaBrainsproduct po;
	public QaBrainCart ca;
	public QaBrainCheckout cho;

	@BeforeTest
	public void setup() {
		reporter=new ExtentSparkReporter("./Reports/myreport1.htm1");
	    reporter.config().setDocumentTitle("Automationreport");
		reporter.config().setReportName("functional test");
        reporter.config().setTheme (Theme.DARK);
		extent=new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("hostname", "localhost");
		extent.setSystemInfo("os", "windows10");
		extent.setSystemInfo("testername", "abc");
		extent.setSystemInfo("Browser Name", "chrome");
		driver = new ChromeDriver();
		driver.get("https://practice.qabrains.com/ecommerce/login");
		/*try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		driver.navigate().refresh();
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.navigate().refresh();*/
		driver.manage().window().maximize();
	}

	@BeforeMethod
	public void meth(Method method) {
		//driver.get("https://practice.qabrains.com/ecommerce/login");
		lo = new QaBrainsLogin(driver);
		ho = new QaBrainsHomepage(driver);
		po = new QaBrainsproduct(driver);
		ca = new QaBrainCart(driver);
		cho = new QaBrainCheckout(driver);
		test = extent.createTest(method.getName());
	}
		@AfterMethod
		public void aftmthd (ITestResult result) throws Exception
		{
		if(result.getStatus()==ITestResult.FAILURE)
		{
			test.log(Status.FAIL,"test case failed is"+result.getName()); 
			test.log(Status. FAIL,"test case failed is"+result.getThrowable());

			}else if(result.getStatus()==ITestResult.SKIP)
			{
			test.log(Status. SKIP, "test case skipped is"+result.getName());
			}
			else if(result.getStatus()==ITestResult.SUCCESS)
			{
			test.log(Status. PASS, "test case  passed is"+result.getName());
			}
		}
	
	  @AfterTest 
	  public void teardown() {
	   extent.flush(); 
	   }
	 
}
 

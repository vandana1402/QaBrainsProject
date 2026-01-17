package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class QaBrainsLogin {
WebDriver driver;
@FindBy(xpath="//*[@id=\"email\"]")
WebElement emailid;
@FindBy(xpath="//*[@id=\"password\"]") 
WebElement pass;
@FindBy(xpath="//*[@type=\"submit\"]")
WebElement login;
@FindBy(xpath="/html/body/div/div/div/div/form/div/div[1]/p")
WebElement usererrormessage;
@FindBy(xpath="/html/body/div/div/div/div/form/div/div[2]/p")
WebElement passerrormessage;
//constructor
public QaBrainsLogin (WebDriver driver) {
	this.driver= driver;
	PageFactory.initElements(driver, this);
}

public void logincredential(String email,String password)
{
	emailid.sendKeys(email);
	pass.sendKeys(password);
	
}
public void clearmess()
{
	emailid.clear();
	pass.clear();
}
public boolean incorrectemail() {
	try 
	{
	return usererrormessage.isDisplayed();
	}
catch(Exception e)
{
return false;	
}
}
public boolean incorrectepass(){
	try 
{
return passerrormessage.isDisplayed();
}
catch(Exception e)
{
return false;	
}
}
public void loginbut()
{
	login.click();
}

}


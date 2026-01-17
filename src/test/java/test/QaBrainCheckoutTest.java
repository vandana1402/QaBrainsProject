package test;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.QaBrainsBase;

public class QaBrainCheckoutTest extends QaBrainsBase{
@Test
public void checkoutpg()
{
	cho.cartoption();
	cho.checkoutclick();
	Assert.assertTrue(cho.defaultemail());
	System.out.println("login email id is present as default");
	cho.name("vandana", "s");
	cho.zipcode();
	cho.continueop();
	
	String actualdetails=cho.shippinginfor();
	String expdetails="vandanas 25896";
	SoftAssert softAssert1 = new SoftAssert();
	softAssert1.assertEquals(actualdetails, expdetails);
	System.out.println("shipping details mismatch");
	
	String actual=cho.totalamount();
	String expamount="$373.80";
	softAssert1.assertEquals(actual, expamount);
	System.out.println("price matched");
	
	cho.finfishbut();
	Assert.assertTrue(cho.conformpage());
	System.out.println("conformessage is displayed");
	cho.continuefinalbutt();
	cho.profilelogo();
	Assert.assertTrue(cho.logoutpopup());
	System.out.println("logout popup message displayed");
	cho.logoutoption();
}
}

package test;

import java.util.Set;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.QaBrainsBase;

public class QaBrainsHomepageTest extends QaBrainsBase {
	@Test
	public void navigate()
	{
		String expurl="https://practice.qabrains.com/ecommerce";
		String actualurl=ho.navigation();
		Assert.assertEquals(actualurl, expurl);
		System.out.println("the login page navigated to homepage after clicking login");
	}
	

	@Test(priority = 1)
	public void logos() throws InterruptedException {
		boolean result = ho.logos();
		Assert.assertTrue(result);
		System.out.println("logo id displayed");
	}

	@Test(priority = 2)
	public void lhorder() {
		ho.order();
		ho.lowtohigh();
	}

	@Test(priority = 3)
	public void cicon() {
		Assert.assertTrue(ho.carticon());
		System.out.println("cart icon visible");
	}

	@Test(priority = 4)
	public void picon() {
		Assert.assertTrue(ho.profileicon());
		System.out.println("profile icon visible");
	}

	@Test(priority = 5)
	public void product() {
		ho.product1();
		ho.backpage();
	}
	
	@Test(priority = 7)
	public void wishlistbutton() {

		ho.wishlist();
	}

	@Test(priority = 8)
	public void wishmessage() {
		ho.wishlist();
		Assert.assertTrue(ho.message());
		System.out.println("add to favorite message displayed");
	}

	@Test(priority = 9)
	public void links() {
		int l=ho.link();
		System.out.println("totallink="+l);

	}
}


package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.QaBrainsBase;

public class QaBrainsProductTest extends QaBrainsBase {
	@Test
	public void productitem1() throws Exception {
		po.product1();
		po.quantitybut();
		po.addtocart1();
		po.backpage();
		Thread.sleep(3000);
	}

	@Test
	public void productitem2() {
		po.product2();
		po.addtocart2();
		po.backclick();
	}
	@Test
	public void removefromcart() throws Exception {
		po.remove();
		Assert.assertTrue(po.messagerem());
		System.out.println("remove from cart message is displayed");
		Thread.sleep(3000);
	}
	
}
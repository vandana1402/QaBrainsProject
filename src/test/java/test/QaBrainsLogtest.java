package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.QaBrainsBase;

public class QaBrainsLogtest extends QaBrainsBase {
	@Test(priority=1)
	public void invalidcredential() throws InterruptedException
	{
		lo.logincredential("test@qabrain.com", "test@123");
		lo.loginbut();
		Thread.sleep(5000);
		Assert.assertTrue(lo.incorrectemail());
		System.out.println("error message displayed");
		Assert.assertTrue(lo.incorrectepass());
		System.out.println("error message displayed");
	}
	@Test(priority=2)
	public void clearthetext1()
	{
		lo.clearmess();
	}
	@Test(priority=2)
	public void validcredential() throws Exception
	{
		lo.logincredential("test@qabrains.com", "Password123");
		lo.loginbut();
		Thread.sleep(5000);
	}
	

}

	/*@Test(priority=1)
	public void invalidcredential() throws InterruptedException
	{
		lo.logincredential("test@qabrain.com", "test@123");
		lo.loginbut();
		Thread.sleep(5000);
		Assert.assertTrue(lo.incorrectemail());
		System.out.println("error message displayed");
		Assert.assertTrue(lo.incorrectepass());
		System.out.println("error message displayed");
	}
	/*@Test(priority=2)
	public void clearthetext1()
	{
		lo.clearmess();
	}
	@Test(priority=2)
	public void validcredential() throws Exception
	{
		lo.logincredential("test@qabrains.com", "Password123");
		lo.loginbut();
		Thread.sleep(5000);
	}*/
	


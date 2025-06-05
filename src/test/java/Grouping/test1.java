package Grouping;

import org.testng.annotations.Test;

public class test1
{
	@Test(groups= {"smoke"})
	public void m1()
	{
		System.out.println("login1");

	}
	@Test(groups= {"regression"})
	public void m2()
	{
		System.out.println("fill the form2");
	}
	@Test(groups= {"functional","regression","sanity"})
	public void m3()
	{
		System.out.println("submit form2");
	}
	@Test(groups= {"functional","sanity"})
	public void m4()
	{
		System.out.println("verify the table2");
	}

}
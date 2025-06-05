package Grouping;

import org.testng.annotations.Test;

public class Testlevelgrouping
{
@Test(groups= {"smoke","regression","sanity"})
public void m1()
{
	System.out.println("login");

}
@Test(groups= {"regression","sanity"})
public void m2()
{
	System.out.println("fill the form");
}
@Test(groups= {"functional","regression","sanity"})
public void m3()
{
	System.out.println("submit form");
}
@Test(groups= {"functional","regression","sanity"})
public void m4()
{
	System.out.println("verify the table");
}
}

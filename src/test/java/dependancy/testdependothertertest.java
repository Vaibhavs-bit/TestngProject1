package dependancy;

import org.testng.annotations.Test;

public class testdependothertertest 
{
@Test
public void m1()
{
	
	System.out.println(5/0);
}
@Test(dependsOnMethods = {"m1"})
public void m2()
{
	System.out.println("in m2");
}
@Test(dependsOnMethods ={"m1","m2"})
public void m3()
{
	System.out.println("in m3");
}
}

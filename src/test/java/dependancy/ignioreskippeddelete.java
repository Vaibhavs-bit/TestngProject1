package dependancy;

import org.testng.annotations.Test;

public class ignioreskippeddelete
{
	//@Ignore
//	@Test
//	public void m1()
//	{
//		
//		System.out.println(5/0);
//	}
	@Test(dependsOnMethods = {"m1"},ignoreMissingDependencies = true)
	public void m2()
	{
		System.out.println("in m2");
	}
	@Test(dependsOnMethods ={"m1","m2"},ignoreMissingDependencies = true)
	public void m3()
	{
		System.out.println("in m3");
	}
}

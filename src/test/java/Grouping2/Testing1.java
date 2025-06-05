package Grouping2;

import org.testng.annotations.Test;

public class Testing1 
{
	@Test(groups = {"smoke"})
    public void testA1() {
        System.out.println("groupA - smoke");
    }

    @Test(groups = {"regression"})
    public void testA2() {
        System.out.println("groupA - regression");
    }
}

package Dataprovider;

import org.testng.annotations.Test;

public class datataker 
{
@Test(dataProvider = "testdata",dataProviderClass = dataprovider.class)
public void m1(String s1,String s2)
{
 System.out.println(s1+""+s2);
}

}

package Alltheprograms;

import org.testng.annotations.Test;

public class countwords
{
@Test
public void countword()
{
	String words=" yes i am able to do it";
	int count=0;
	char ch=0;
	
	for(int i=0; i<words.length(); i++)
	{
	  ch=words.charAt(i);
	  if(ch==' ')
	  {
		count++;
	  }
	}
	System.out.println("total word pre-sent  :"+count);
}
 }

package Alltheprograms;

import org.testng.annotations.Test;

public class countrepeatedchar 
{
@Test
public void countchar()
{
	String str="Automating testing";
	String str1=str.toLowerCase();
	char character='a';
	char ch=0;
	int count=0;
	char c=0;
	

	for(int i=0; i<str1.length(); i++)
	{
		ch=str1.charAt(i);
		if(ch==character)
		{
		   c=ch;
		  count++;
		}
	}
	
	System.out.println(" chacater repested :"+c+" count :"+count); 
}
}


package Alltheprograms;

import org.testng.annotations.Test;

public class DuplicateCharsSimple 
{
@Test
public void Duplicate()
{
	String str="Suntechnology Integrator Private Limited";
	str=str.toLowerCase();
	
	for(int i=0; i<str.length(); i++)
	{
		char ch=str.charAt(i);
		
		int count=0;
		
		if(ch !=' ' && str.indexOf(ch)==i)
		{
		    
			for(int j=0; j<str.length(); j++)
			{
				if(ch==str.charAt(j))
				{
				count++;
			}
		}
		if(count>1)
		{
			System.out.println(""+ch+" \"   = time\"  "+count+"");
		}
		
	}
	
	}
}
}


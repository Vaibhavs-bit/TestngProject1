package Alltheprograms;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

public class findtheduplicatecharcter 
{
	@Test
	public void duplicate()
	{
		
		String str= "banaglorcity";
		str=str.toLowerCase();
		
		Map<Character, Integer> ch;
		ch = new HashMap<>();
		
		for(char c:str.toCharArray())
		{
			if(ch.containsKey(c))
			{
				ch.put(c, ch.get(c)+1);//more than one count
			}
			else
			{
				ch.put(c, 1);//only one char assign 1
			}
		}
		
	for(Map.Entry<Character,Integer> entry : ch.entrySet())
	{
		System.out.println(""+entry.getKey()+" = "+entry.getValue());
	}
	}
		   
}


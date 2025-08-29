package Alltheprograms;

import java.util.HashMap;

public class occure
{
public static void main(String[] args)
{
	String s="Automation_testing";
	HashMap<Character,Integer> map= new HashMap<>();
	
	
	for(char c:s.toCharArray())
		{
		 map.put(c, map.getOrDefault(c,0)+1);
		}
	for(char c:map.keySet())
	{
		
//		if(c=='t'&c=='')
//		{
//		System.out.println(c+"  : "+map.get(c));
//		}
		System.out.println(c+"  : "+map.get(c));
	}
}
}

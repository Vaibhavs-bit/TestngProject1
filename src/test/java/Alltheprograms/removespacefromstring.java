package Alltheprograms;

import org.testng.annotations.Test;

public class removespacefromstring 
{
   @Test
   public void removespace()
   {
	   String str ="j a v a  p r o g r a m";
	   String result = "";
	   
	   for(int i=0; i<str.length(); i++)//find the lenght
	   {
		   char ch=str.charAt(i);//store it in character
		   if(ch!=' ')//compare the Charactr wirh space
		   {
			   result+=ch;//store the filtered character
		   }
	   }
	   System.out.println("space got removeed :"+result);//print all the string
       }
   }

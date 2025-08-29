package Alltheprograms;



import org.testng.annotations.Test;

public class Reversestring 
{
@Test
public void reverse()
{
	String str="Testing";
	String reverse="";
    for(int i=str.length()-1; i>=0; i--)
    {
    	reverse+=str.charAt(i);
    }
    System.out.println("Real string :"+str);
    System.out.println("Reverse string :"+reverse);
}
}

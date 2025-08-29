import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicate 
{
	public static void main(String[] arges)
	{
		String text="suntsssssechnology";
		Set<Character> set = new LinkedHashSet<>();
		
		for(char c:text.toCharArray())
		{
				set.add(c);
		}
		StringBuilder duplicate = new StringBuilder();
		
			for(char c:set)
			{
			duplicate.append(c);
			}
	
		System.out.println("Duplicate are removed    : "+duplicate);
	
	}
}



package Alltheprograms;



import org.testng.annotations.Test;

public class countwordoccure 
{
@Test
public void occur() {
    String str = "test is a test of test nad test having test";
    String target = "test";
    int count = 0;
    String word = "";

    for (int i = 0; i < str.length(); i++) {
        char ch = str.charAt(i);

        if (ch != ' ') 
        {
            // Build current word character by character
            word += ch;
        }
        else 
        {
            // When space encountered, check the current word
            if (word.equals(target)) 
            {
                count++;
            }
            // Reset word for next word
            word = "";
        }
    }
    // Check last word after loop ends (if no trailing space)
    if (word.equals(target)) {
        count++;
    }

    System.out.println("The word \"" + target + "\" occurred " + count + " times.");
}
}





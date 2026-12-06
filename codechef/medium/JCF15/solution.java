// Click on Submit to check the output
import java.util.*;

class Codechef
{
	public static void main (String[] args)
	{
        ArrayList<String> names = new ArrayList<String>();
        
        names.add("John");
        names.add("Jane");
        names.add("Bob");
        
        Iterator<String> iterator = names.iterator();
        
        while(iterator.hasNext()) {
            System.out.println(iterator.next());
        }
	}
}
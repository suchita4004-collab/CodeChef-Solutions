// Update the '_' to solve the problem
import java.util.*;

class Codechef
{
	public static void main (String[] args)
	{
        Map<String, Double> map = new TreeMap<String, Double>();
        
        map.put("Bob", 6.0);
        map.put("Charlie", 5.9);
        map.put("Alice", 5.6);
        
        map.remove("Charlie");
        
        System.out.println(map);
	}
}
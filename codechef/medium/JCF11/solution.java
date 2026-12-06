// Click Submit to check the output
import java.util.*;

class Codechef
{
	public static void main (String[] args)
	{
        Map<String, Integer> cart = new LinkedHashMap<>();
        
        cart.put("apple", 1);
        cart.put("orange", 2);
        cart.put("banana", 3);
        
        int orangeCount = cart.get("orange");
        
        System.out.println(orangeCount);
        System.out.println(cart);
	}
}
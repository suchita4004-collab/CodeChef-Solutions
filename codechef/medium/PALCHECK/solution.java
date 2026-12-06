import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		int l = 0, r = s.length() - 1;
		boolean isPal = true;

		while(l < r){
			if(s.charAt(l) != s.charAt(r)){
				isPal = false;
				break;
			}
			l++;
			r--;
		}

		System.out.println(isPal ? "True" : "False");
	}
}

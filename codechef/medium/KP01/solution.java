import java.util.*;
import java.lang.*;
import java.io.*;

class Mobile {
    String companyName;
    long mobileNumber;
    double cost;

    Mobile(String companyName, long mobileNumber, double cost) {
        this.companyName = companyName;
        this.mobileNumber = mobileNumber;
        this.cost = cost;
    }

    // Overloaded method: search by company name
    public String search(String companyName) {
        if (this.companyName.equals(companyName)) {
            return String.valueOf(mobileNumber);
        }
        return null;
    }

    // Overloaded method: search by mobile number
    public String search(long mobileNumber) {
        if (this.mobileNumber == mobileNumber) {
            return companyName;
        }
        return null;
    }
}

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        List<Mobile> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String name = sc.next();
            long number = sc.nextLong();
            double cost = sc.nextDouble();
            list.add(new Mobile(name, number, cost));
        }

        int q = sc.nextInt();

        while (q-- > 0) {
            int type = sc.nextInt();

            if (type == 1) {
                String name = sc.next();
                boolean found = false;

                for (Mobile m : list) {
                    String res = m.search(name);
                    if (res != null) {
                        System.out.println(res);
                        found = true;
                        break;
                    }
                }

                if (!found) System.out.println("Not Found");

            } else if (type == 2) {
                long number = sc.nextLong();
                boolean found = false;

                for (Mobile m : list) {
                    String res = m.search(number);
                    if (res != null) {
                        System.out.println(res);
                        found = true;
                        break;
                    }
                }

                if (!found) System.out.println("Not Found");
            }
        }

        sc.close();
	}
}
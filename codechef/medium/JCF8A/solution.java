// Update the '_' to solve the problem
import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        int size = 4;
        
        ArrayList<Integer> list1 = new ArrayList<>();
        for (int i = 0; i < size; i++) {
         list1.add(read.nextInt());
        }
        
        ArrayList<Integer> list2 = new ArrayList<>();
        for (int i = 0; i < size; i++) {
         list2.add(read.nextInt());
        }
        
        Set<Integer> set =new HashSet<>();
        set.addAll(list1);
        set.addAll(list2);
        
        ArrayList<Integer> union = new ArrayList<>(set);
        Collections.sort(union);
        
        System.out.println("Union of the lists: " + union);
    }
}

// Update the '_' to solve the problem
import java.util.*;
class Codechef {
    public static void main(String[] args) {
        // Create and populate the first user's friend list
        List<String> user1Friends = new ArrayList<>();
        user1Friends.add("Alice");
        user1Friends.add("Bob");
        user1Friends.add("Charlie");
        user1Friends.add("David");

        // Create and populate the second user's friend list
        List<String> user2Friends = new ArrayList<>();
        user2Friends.add("Bob");
        user2Friends.add("Eve");
        user2Friends.add("Alice");

        // Initialize a LinkedHashSet to store common friends
        Set<String> commonFriends = new LinkedHashSet<>();

        // Iterate through the friends in the first user's friend list
        for (String friend : user1Friends) {
            // Check if the friend exists in the second user's friend list
            if (user2Friends.contains(friend)) {
                // If the friend is found in both lists, add to the commonFriends set
                commonFriends.add(friend);
            }
        }

        // Print the set of common friends
        System.out.println("Common friends: " + commonFriends);
    }
}
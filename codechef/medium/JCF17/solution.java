import java.util.*;

class Codechef {

    public static void main(String[] args) {
        LinkedList<String> contacts = new LinkedList<>();

        // Adding initial contacts
        contacts.add("Alice");
        contacts.add("Bob");
        contacts.add("Charlie");

        // New contact to be inserted
        String newContact = "Barbara";

        // Creating a ListIterator to iterate through the contact list
        ListIterator<String> iterator = contacts.listIterator();

        // Finding the correct position to insert the new contact
        while (iterator.hasNext()) {
            int comparison = iterator.next().compareTo(newContact);

            if (comparison == 0) {
                System.out.println("The contact already exists.");
                break;
            } else if (comparison > 0) {
                iterator.previous(); // Move the iterator back
                iterator.add(newContact);
                break;
            }
        }

        if (!iterator.hasNext()) {
            iterator.add(newContact);
        }

        // Displaying the updated contact list
        System.out.println("Updated Contact List:");
        for (String contact : contacts) {
            System.out.println(contact);
        }
    }
}
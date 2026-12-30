import java.util.*;

public class SocialMediaNetwork {

    // Store users
    static ArrayList<String> users = new ArrayList<>();

    // Store user connections using adjacency list
    static HashMap<String, HashSet<String>> network = new HashMap<>();

    // Add a new user
    static void addUser(String name) {
        if (network.containsKey(name)) {
            System.out.println("User already exists!");
        } else {
            users.add(name);
            network.put(name, new HashSet<>());
            System.out.println("User added successfully!");
        }
    }

    // Add friendship between two users
    static void addFriend(String user1, String user2) {
        if (network.containsKey(user1) && network.containsKey(user2)) {
            if (user1.equals(user2)) {
                System.out.println("A user cannot be friends with themselves!");
                return;
            }

            network.get(user1).add(user2);
            network.get(user2).add(user1);

            System.out.println("Friendship added successfully!");
        } else {
            System.out.println("One or both users do not exist!");
        }
    }

    // Display all users
    static void displayUsers() {
        System.out.println("\nAll Users:");
        if (users.isEmpty()) {
            System.out.println("No users available.");
            return;
        }

        for (String user : users) {
            System.out.println(user);
        }
    }

    // Display friends of a user
    static void displayFriends(String name) {
        if (network.containsKey(name)) {
            System.out.println("Friends of " + name + ": "
                    + network.get(name));
        } else {
            System.out.println("User not found!");
        }
    }

    // Check friendship
    static void checkFriendship(String user1, String user2) {
        if (network.containsKey(user1) && network.containsKey(user2)) {
            if (network.get(user1).contains(user2)) {
                System.out.println(user1 + " and " + user2
                        + " are friends.");
            } else {
                System.out.println(user1 + " and " + user2
                        + " are not friends.");
            }
        } else {
            System.out.println("One or both users do not exist!");
        }
    }

    // Remove friendship
    static void removeFriend(String user1, String user2) {
        if (network.containsKey(user1) && network.containsKey(user2)) {
            if (network.get(user1).remove(user2)) {
                network.get(user2).remove(user1);
                System.out.println("Friendship removed successfully!");
            } else {
                System.out.println("They are not friends.");
            }
        } else {
            System.out.println("One or both users do not exist!");
        }
    }

    // Display complete network
    static void displayNetwork() {
        System.out.println("\nSocial Network:");

        if (network.isEmpty()) {
            System.out.println("No users available.");
            return;
        }

        for (String user : network.keySet()) {
            System.out.println(user + " -> " + network.get(user));
        }
    }

    // Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== SOCIAL MEDIA NETWORK =====");
            System.out.println("1. Add User");
            System.out.println("2. Display Users");
            System.out.println("3. Add Friendship");
            System.out.println("4. View Friends");
            System.out.println("5. Check Friendship");
            System.out.println("6. Remove Friendship");
            System.out.println("7. Display Network");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter user name: ");
                    String name = sc.nextLine();
                    addUser(name);
                    break;

                case 2:
                    displayUsers();
                    break;

                case 3:
                    System.out.print("Enter first user: ");
                    String u1 = sc.nextLine();

                    System.out.print("Enter second user: ");
                    String u2 = sc.nextLine();

                    addFriend(u1, u2);
                    break;

                case 4:
                    System.out.print("Enter user name: ");
                    String friendName = sc.nextLine();
                    displayFriends(friendName);
                    break;

                case 5:
                    System.out.print("Enter first user: ");
                    String c1 = sc.nextLine();

                    System.out.print("Enter second user: ");
                    String c2 = sc.nextLine();

                    checkFriendship(c1, c2);
                    break;

                case 6:
                    System.out.print("Enter first user: ");
                    String r1 = sc.nextLine();

                    System.out.print("Enter second user: ");
                    String r2 = sc.nextLine();

                    removeFriend(r1, r2);
                    break;

                case 7:
                    displayNetwork();
                    break;

                case 8:
                    System.out.println("Thank you for using Social Media Network!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}
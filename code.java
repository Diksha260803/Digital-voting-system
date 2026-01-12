import java.util.*;

class OnlineVotingSystem {

    static Scanner sc = new Scanner(System.in);

    // Store candidates and votes
    static HashMap<Integer, String> candidates = new HashMap<>();
    static HashMap<Integer, Integer> votes = new HashMap<>();

    // Track voters who already voted
    static HashSet<String> votedVoters = new HashSet<>();

    public static void main(String[] args) {

        // Initialize candidates
        candidates.put(1, "Alice");
        candidates.put(2, "Bob");
        candidates.put(3, "Charlie");

        for (int id : candidates.keySet()) {
            votes.put(id, 0);
        }

        while (true) {
            System.out.println("\n--- ONLINE VOTING SYSTEM ---");
            System.out.println("1. Vote");
            System.out.println("2. View Results (Admin)");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    vote();
                    break;
                case 2:
                    showResults();
                    break;
                case 3:
                    System.out.println("Thank you for using the Voting System.");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void vote() {
        System.out.print("Enter your Voter ID: ");
        String voterId = sc.nextLine();

        if (votedVoters.contains(voterId)) {
            System.out.println("You have already voted!");
            return;
        }

        System.out.println("\nCandidates:");
        for (int id : candidates.keySet()) {
            System.out.println(id + ". " + candidates.get(id));
        }

        System.out.print("Enter candidate number: ");
        int candidateId = sc.nextInt();

        if (!candidates.containsKey(candidateId)) {
            System.out.println("Invalid candidate!");
            return;
        }

        votes.put(candidateId, votes.get(candidateId) + 1);
        votedVoters.add(voterId);

        System.out.println("Vote cast successfully!");
    }

    static void showResults() {
        System.out.print("Enter Admin Password: ");
        String password = sc.nextLine();

        if (!password.equals("admin123")) {
            System.out.println("Incorrect password!");
            return;
        }

        System.out.println("\n--- VOTING RESULTS ---");
        for (int id : candidates.keySet()) {
            System.out.println(candidates.get(id) + " : " + votes.get(id) + " votes");
        }
    }
}

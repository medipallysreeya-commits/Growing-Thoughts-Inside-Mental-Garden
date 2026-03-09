import java.util.*;

public class GrowingThoughts {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Login Loop
        boolean loggedIn = false;
        while (!loggedIn) {
            loggedIn = login(); 
        }

        // Main Menu
        int choice;
        do {
            System.out.println("\n-------------------------------------------");
            System.out.println("\n             MENTAL GARDEN                 ");
            System.out.println("\n-------------------------------------------");
            System.out.println("1 Home");
            System.out.println("2 Seeds");
            System.out.println("3 Growth");
            System.out.println("4 Care");
            System.out.println("5 Weeds");
            System.out.println("6 Survey");
            System.out.println("7 Case Studies");
            System.out.println("8 Medicines");
            System.out.println("9 Guide");
            System.out.println("10 Recovery");
            System.out.println("0 Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    home();
                    break;
                case 2:
                    seeds();
                    break;
                case 3:
                    growth();
                    break;
                case 4:
                    care();
                    break;
                case 5:
                    weeds();
                    break;
                case 6:
                    survey();
                    break;
                case 7:
                    caseStudies();
                    break;
                case 8:
                    medicines();
                    break;
                case 9:
                    guide();
                    break;
                case 10:
                    recovery();
                    break;
                case 0:
                    System.out.println("Exiting Mental Garden...");
                    break;
                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 0);
    }

    // ------------------ LOGIN ------------------
    static boolean login() {
    sc.nextLine(); // consume newline
    System.out.print("Enter Email: ");
    String email = sc.nextLine();
    System.out.print("Enter Password: ");
    String password = sc.nextLine();

    // Always login successfully
    System.out.println("\nLogin Successful! Welcome to Mental Garden, " + email + "!");
    return true;
}

    // ------------------ HOME ------------------
    static void home() {
        System.out.println("\nWelcome to Mental Garden");
        System.out.println("• Thoughts are like seeds in a garden");
        System.out.println("• Positive thinking improves mental health");
        System.out.println("• Mental health affects emotions and behaviour");
        System.out.println("• Stress and anxiety are common today");
        System.out.println("• Self care and awareness are important");
        System.out.println("• A healthy mind leads to a healthy life");
    }

    // ------------------ SEEDS (ArrayList) ------------------
    static void seeds() {
        ArrayList<String> ideas = new ArrayList<>();
        ideas.add("Meditation");
        ideas.add("Positive Thinking");
        ideas.add("Exercise");
        ideas.add("Reading Books");
        ideas.add("Talking to Friends");

        System.out.println("\nSeeds (Ideas for mental growth):");
        for (String s : ideas)
            System.out.println("• " + s);
    }

    // ------------------ GROWTH ------------------
    static void growth() {
        LinkedList<String> progress = new LinkedList<>();
        progress.add("Started meditation");
        progress.add("Practiced breathing exercises");
        progress.add("Daily journaling");
        progress.add("Improved sleep habits");

        System.out.println("\nGrowth Progress (Most recent first):");
        Iterator<String> desc = progress.descendingIterator(); // reverse traversal
        while (desc.hasNext())
            System.out.println("• " + desc.next());
    }

    // ------------------ CARE ------------------
    static void care() {
        Queue<String> habits = new LinkedList<>();
        habits.add("Drink water");
        habits.add("Walk 20 minutes");
        habits.add("Talk to a friend");
        habits.add("Take deep breaths");
        habits.add("Sleep properly");

        System.out.println("\nDaily Mental Care:");
        for (String h : habits)
            System.out.println("• " + h);
    }

    // ------------------ WEEDS ------------------
    static void weeds() {
        System.out.println("\nMental Weeds (Negative Factors):");
        System.out.println("• Stress");
        System.out.println("• Anxiety");
        System.out.println("• Depression");
        System.out.println("• Overthinking");
        System.out.println("• Social isolation");
        System.out.println("• Lack of sleep");
    }

    // ------------------ SURVEY ------------------
    static void survey() {
    int responses[] = { 3, 5, 2, 6 };
    int ages[] = { 35, 18, 45, 24 };

    System.out.println("\nSurvey Result Graph:");
    for (int i = 0; i < responses.length; i++) {
        System.out.print("Age " + ages[i] + " : ");
        for (int j = 0; j < responses[i]; j++)
            System.out.print("*");
        System.out.println(" (" + responses[i] + ")");
    }

    System.out.println("\n* Each bar shows stress level (more stars = more stress)");
}
    // ------------------ CASE STUDIES ------------------
    static void caseStudies() {
        System.out.println("\nCase Studies:");
        System.out.println("• Student stress due to exams");
        System.out.println("• Work pressure leading to anxiety");
        System.out.println("• Social media affecting confidence");
        System.out.println("• Lack of sleep causing mood swings");
        System.out.println("• Isolation increasing depression");
    }

    // ------------------ MEDICINES ------------------
    static void medicines() {
    //  Full medicines list
    HashMap<String, Integer> meds = new LinkedHashMap<>();
    meds.put("Sertraline", 250);
    meds.put("Fluoxetine", 300);
    meds.put("Escitalopram", 350);
    meds.put("Duloxetine", 400);
    meds.put("Buspirone", 150);
    meds.put("Bupropion", 500);
    meds.put("Paroxetine", 320);
    meds.put("Citalopram", 280);
    meds.put("Venlafaxine", 450);
    meds.put("Amitriptyline", 220);
    meds.put("Clonazepam", 200);
    meds.put("Alprazolam", 180);
    meds.put("Diazepam", 170);
    meds.put("Lorazepam", 190);
    meds.put("Mirtazapine", 350);
    meds.put("Trazodone", 330);

    List<Map.Entry<String, Integer>> sortedMeds = new ArrayList<>(meds.entrySet());
    sortedMeds.sort(Map.Entry.comparingByValue()); // ascending price

    System.out.println("\nAvailable Medicines (sorted by price):");
    int index = 1;
    for (Map.Entry<String, Integer> entry : sortedMeds) {
        System.out.println(index + ". " + entry.getKey() + " -> ₹" + entry.getValue());
        index++;
    }

    sc.nextLine(); // consume newline
    System.out.println("\nEnter medicine numbers to buy separated by comma (e.g., 1,3,5): ");
    String input = sc.nextLine();

    String[] selections = input.split(",");
    int totalPrice = 0;

    // 4 Process selections
    for (String sel : selections) {
        try {
            int num = Integer.parseInt(sel.trim());
            if (num > 0 && num <= sortedMeds.size()) {
                Map.Entry<String, Integer> med = sortedMeds.get(num - 1);
                System.out.println("• " + med.getKey() + " -> ₹" + med.getValue());
                totalPrice += med.getValue();
            } else {
                System.out.println("• Invalid selection: " + sel);
            }
        } catch (NumberFormatException e) {
            System.out.println("• Invalid input: " + sel);
        }
    }

    System.out.println("\nTotal Price: ₹" + totalPrice);
    System.out.println("Estimated Delivery: 3 days");
    System.out.println("Thank you for your purchase!");
}

    // ------------------ GUIDE ------------------
    static void guide() {
        sc.nextLine();
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter your issue: ");
        String issue = sc.nextLine();
        System.out.print("How many months have you had this issue? ");
        int months = sc.nextInt();

        System.out.println("\nHello " + name);
        System.out.println("\nSuggestions:");
        System.out.println("• Practice meditation daily");
        System.out.println("• Maintain healthy sleep routine");
        System.out.println("• Reduce phone and social media usage");
        System.out.println("• Exercise regularly");
        System.out.println("• Talk to trusted friends or family");
        System.out.println("• Write a daily journal");

        System.out.println("\nPossible Medicines:");
        if (issue.toLowerCase().contains("stress")) {
            System.out.println("• Ashwagandha");
            System.out.println("• Magnesium supplements");
        } else if (issue.toLowerCase().contains("anxiety")) {
            System.out.println("• Alprazolam (doctor prescribed)");
        } else if (issue.toLowerCase().contains("depression")) {
            System.out.println("• Fluoxetine (doctor prescribed)");
        } else {
            System.out.println("• Multivitamins");
        }

        if (months >= 6)
            System.out.println("\nAdvice: Please consult a doctor or therapist.");
        else
            System.out.println("\nAdvice: Lifestyle improvement may help.");
    }

    // ------------------ RECOVERY ------------------
    static void recovery() {

        System.out.println("\nRecovery Steps:");
        System.out.println("• Identify negative thoughts");
        System.out.println("• Replace them with positive actions");
        System.out.println("• Maintain social connections");
        System.out.println("• Practice gratitude daily");
        System.out.println("• Seek professional help if needed");
        System.out.println("• Recovery takes time and patience");
    }
}
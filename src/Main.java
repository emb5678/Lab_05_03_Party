import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("What is your party affiliation?");
        String partyAffiliation = scanner.nextLine();



        if (partyAffiliation.equalsIgnoreCase("D")) {
            System.out.println("Donkey");
        }

        if (partyAffiliation.equalsIgnoreCase("R")) {
            System.out.print("Elephant");
        }

        if (partyAffiliation.equalsIgnoreCase("I")) {
            System.out.print("Person");
        }
        scanner.close();
    }
}
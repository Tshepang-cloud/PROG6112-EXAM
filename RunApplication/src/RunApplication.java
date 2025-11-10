
import java.util.Scanner;

public class RunApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Batsman's Name:");
        String batsmanName = scanner.nextLine();

        System.out.println("Enter Stadium Name:");
        String stadiumName = scanner.nextLine();

        System.out.println("Enter Total Runs Scored:");
        String runsScored = scanner.nextLine();

        // ✅ Using existing class, no need to create another one
        CricketRunsScored cr = new CricketRunsScored(batsmanName, stadiumName, runsScored);

        // Print the report
        cr.printReport();

        scanner.close();
    }
}

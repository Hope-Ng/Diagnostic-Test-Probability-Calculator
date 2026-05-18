import java.util.Scanner;

public class DiagnosticTest {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        double prevalence;
        double sensitivity;
        double specificity;

        System.out.print("Enter disease prevalence: ");
        prevalence = s.nextDouble() / 100;

        System.out.print("Enter test sensitivity: ");
        sensitivity = s.nextDouble() / 100;

        System.out.print("Enter test specificity: ");
        specificity = s.nextDouble() / 100;

        double positive = (sensitivity * prevalence) / ((sensitivity * prevalence) + ((1 - specificity) * (1 - prevalence)));
        double negative = ((1 - sensitivity) * prevalence) / (((1 - sensitivity) * prevalence) + (specificity * (1 - prevalence)));

        System.out.println("\n--- Results ---");
        System.out.println("Probability of disease if test is positive: " + (positive * 100) + "%");
        System.out.println("Probability of disease if test is negative: " + (negative * 100) + "%");

        s.close();
    }
}
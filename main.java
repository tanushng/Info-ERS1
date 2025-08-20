import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Eingabe: Alter des Mitarbeiters
        System.out.print("Geben Sie das Alter des Mitarbeiters ein: ");
        int alter = scanner.nextInt();

        // Eingabe: Beschäftigungsjahre im Unternehmen
        System.out.print("Geben Sie die Anzahl der Beschäftigungsjahre im Unternehmen ein: ");
        int beschaeftigungsjahre = scanner.nextInt();

        // Eingabe: Normaler Arbeitslohn
        System.out.print("Geben Sie den normalen Arbeitslohn ein: ");
        double arbeitslohn = scanner.nextDouble();

        double jubilaeumsgeld;

        // Bedingungen prüfen
        if (alter >= 50 && beschaeftigungsjahre >= 25) {
            jubilaeumsgeld = arbeitslohn * 0.5;
        } else if (beschaeftigungsjahre >= 20 || alter > 55) {
            jubilaeumsgeld = arbeitslohn * 0.4;
        } else {
            jubilaeumsgeld = arbeitslohn * 0.35;
        }

        // Ergebnis ausgeben
        System.out.printf("Das Jubiläumsgeld beträgt: %.2f Euro%n", jubilaeumsgeld);

        scanner.close();
    }
}
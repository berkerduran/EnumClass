import java.util.Scanner;

enum Day {
    SUNDAY("Kapalı"),
    MONDAY("9:00 - 17:00"),
    TUESDAY("9:00 - 17:00"),
    WEDNESDAY("9:00 - 17:00"),
    THURSDAY("9:00 - 17:00"),
    FRIDAY("9:00 - 17:00"),
    SATURDAY("10:00 - 14:00"); // Cumartesi yarım gün örneği

    private final String workingHours;

    // Constructor
    Day(String workingHours) {
        this.workingHours = workingHours;
    }

    // Çalışma saatini döndüren metot
    public String getWorkingHours() {
        return workingHours;
    }
}
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Haftanın günlerinden birini girin (örn: MONDAY): ");
        String input = scanner.next().toUpperCase();

        try {
            Day selectedDay = Day.valueOf(input);
            System.out.println(selectedDay + " günü çalışma saatleri: " + selectedDay.getWorkingHours());
        } catch (IllegalArgumentException e) {
            System.out.println("Geçersiz gün girdiniz!");
        }

        scanner.close();
        }
    }

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the person's name: ");
        String name = input.nextLine();

        System.out.print("Enter the speed: ");
        double speed = input.nextDouble();

        SpeedingFines fine = new SpeedingFines(name, speed);
        fine.calculateFine();
        fine.printFine();

        input.close();
    }
}

import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter electricity units consumed: ");
        int units = sc.nextInt();

        double bill;

        if (units <= 100) {
            bill = units * 3;
        } else if (units <= 200) {
            bill = (100 * 3) + (units - 100) * 5;
        } else {
            bill = (100 * 3) + (100 * 5)
                    + (units - 200) * 7;
        }

        System.out.println("\n----- Electricity Bill -----");
        System.out.println("Customer: " + name);
        System.out.println("Units Consumed: " + units);
        System.out.println("Total Bill: Rs. " + bill);

        sc.close();
    }
}

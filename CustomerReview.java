import java.util.Scanner;

class CustomerReview {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== CUSTOMER REVIEW SYSTEM =====");

        System.out.print("Enter customer name: ");
        String name = sc.nextLine();

        System.out.print("Rate our service (1-5): ");
        int rating = sc.nextInt();

        switch(rating) {

            case 1:
                System.out.println("Very Poor Service");
                break;

            case 2:
                System.out.println("Poor Service");
                break;

            case 3:
                System.out.println("Average Service");
                break;

            case 4:
                System.out.println("Good Service");
                break;

            case 5:
                System.out.println("Excellent Service!");
                break;

            default:
                System.out.println("Invalid Rating!");
        }

        if(rating >= 1 && rating <= 5) {
            System.out.println("\nThank you, " + name +
                               ", for your feedback!");
        }

        sc.close();
    }
}

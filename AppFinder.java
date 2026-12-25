import java.util.Scanner;

public class AppFinder {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] apps = {
            "WhatsApp",
            "Instagram",
            "YouTube",
            "Facebook",
            "Snapchat",
            "Spotify",
            "Telegram",
            "Google Maps"
        };

        System.out.print("Enter app name to search: ");
        String search = sc.nextLine();

        boolean found = false;

        for (String app : apps) {
            if (app.equalsIgnoreCase(search)) {
                System.out.println(app + " is found!");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("App not found!");
        }

        sc.close();
    }
}

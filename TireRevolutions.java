public class TireRevolutions {
    public static void main(String[] args) {

        double radius = 7;
        double distance = 11 * 100000; // km to cm

        double circumference = 2 * Math.PI * radius;

        double revolutions = distance / circumference;

        System.out.println("Radius of tire: " + radius + " cm");
        System.out.println("Distance travelled: 11 km");
        System.out.println("Number of revolutions: " 
                           + revolutions);
    }
}

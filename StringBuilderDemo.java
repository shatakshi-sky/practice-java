public class StringBuilderDemo {
    public static void main(String[] args) {

        // Creating a StringBuilder object
        StringBuilder sb = new StringBuilder("Hello");

        // Display original string
        System.out.println("Original String: " + sb);

        // Append - adds text at the end
        sb.append(" World");
        System.out.println("After Append: " + sb);

        // Insert - inserts text at a specific position
        sb.insert(5, " Java");
        System.out.println("After Insert: " + sb);

        // Replace - replaces characters
        sb.replace(6, 10, "Programming");
        System.out.println("After Replace: " + sb);

        // Delete - removes characters
        sb.delete(5, 16);
        System.out.println("After Delete: " + sb);

        // Reverse - reverses the string
        sb.reverse();
        System.out.println("After Reverse: " + sb);

        // Find length
        System.out.println("Length: " + sb.length());
    }
}

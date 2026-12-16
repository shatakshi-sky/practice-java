import java.util.Scanner;

public class ArraySorting {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n, temp;

        System.out.print("Enter the size of array: ");
        n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Sorting the array in ascending order
        for (int i = 0; i < n - 1; i++) {

            for (int j = i + 1; j < n; j++) {

                if (arr[i] > arr[j]) {

                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;

                }
            }
        }

        // Displaying the sorted array
        System.out.println("Array in Ascending Order:");

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}

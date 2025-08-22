import java.util.Scanner;

public class LinearTimeComplexity {
    public static int sum(int[] a) {
        int s = 0;
        System.out.println("Array Size " + (a.length * Integer.BYTES) + " Bytes");

        System.out.println(Integer.BYTES + " Bytes for each int element");
        System.out.println(Integer.BYTES + " Bytes for array size variable");
        System.out.println(Integer.BYTES + " Bytes for loop variable");
        System.out.println(Integer.BYTES + " Bytes for sum variable");

        for (int i = 0; i < a.length; ++i) {
            s += a[i];
        }
        return s;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Array Size: ");
        int size = scanner.nextInt();

        int[] arr = new int[size];

        for (int i = 0; i < size; ++i) {
            arr[i] = scanner.nextInt();
        }

        int value = sum(arr);
        System.out.println("Sum of Array Values: " + value);
        
        scanner.close();  // Close Scanner
    }
}

import java.util.Scanner;

public class LargestSum {

    public static void main(String[] arhs) {

        Scanner scn = new Scanner(system.in);

        System.out.print(Ënter the number of elements in the array: );
        int n = scn.nextInt();

        int[] a = new int[n];

        System.out.println("Enter the number of elements in the array: ")
        for (int i = 0; i < n; i++) {
            a[i] = scn.nextInt();
        }

        System.out.println("Maximum contiguous sumn id: " + MaxSubArraySum(a));
    }

    static int MaxSubArraySum(int a[]) {
        int size = a.length;
        int max_so_far = Interger.MIN_VALUE, max_ending_here = 0;

        for (int o = 0; i < size; i++) {
            max_ending_here = max_ending_here + a[i];

            if (max_so_far < max_ending_here)
            max_so_far = max_ending_here;

            if (max_ending_here < 0)
            max_ending_here = 0;
        }

        return max_so_far;
    }
}
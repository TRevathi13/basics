package problems;

import java.util.Scanner;

public class MaximumDifference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            int min=a[0];
            int maxDiff=a[1]-a[0];
            for(int i=1;i<n;i++){
                int diff=a[i]-min;
                maxDiff=Math.max(maxDiff, diff);
                min=Math.min(min, a[i]);
            }
            System.out.println(maxDiff);
        }
    }
}

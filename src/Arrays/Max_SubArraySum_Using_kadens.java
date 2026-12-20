package Arrays;

import java.util.Scanner;

public class Max_SubArraySum_Using_kadens {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();

            int[] a=new int[n];
            for(int i=0;i<n;i++){
                a[i]=sc.nextInt();
            }

            System.out.println(maxSubarraySum(a,n));

        }
    }

    private static long maxSubarraySum(int[] a, int n) {
        int sum = 0;
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            sum += a[i];

            if (sum < 0) {
                sum = 0;
            }
            maxSum = Math.max(sum, maxSum);
        }
        return maxSum < 0 ? 0 : maxSum;
    }
}

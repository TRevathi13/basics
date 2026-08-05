package problems;

import java.util.Scanner;

public class MissingNumInAnArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while(t-->0){
            int n = sc.nextInt();

            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            long expectedsum=(long) n*(n+1)/2;
            long actualsum=0;

            for(int i=0;i<n;i++){
                actualsum+=a[i];
            }

            long missingnum=expectedsum-actualsum;
            System.out.println(missingnum);
        }

    }
}

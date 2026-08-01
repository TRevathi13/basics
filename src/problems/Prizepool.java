package problems;

import java.util.Scanner;

public class Prizepool {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();

            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            int sum=0;
            int min=Integer.MAX_VALUE;
            for(int i=0;i<n;i++){
                sum+=a[i];
                if(a[i]<min){
                    min=a[i];
                }
            }
            System.out.println(sum-min);
        }
    }
}

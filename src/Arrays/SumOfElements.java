package Arrays;

import java.util.Scanner;

public class SumOfElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-->0){
            int n = sc.nextInt();
            int[] a = new int[n];
            int sum=0;
            for(int i=0;i<n;i++)
                a[i]=sc.nextInt();
            for(int i=0;i<=n-1;i++)
                sum+=a[i];
            System.out.println(sum);
        }
    }
}


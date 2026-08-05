package problems;

import java.util.Scanner;

public class RemoveDuplicates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            if(n==0) {
                System.out.println("length is: 0");
                continue;
            }

            int j=1;
            for(int i=1;i<n;i++){
                if(a[i-1]!=a[i]){
                    a[j]=a[i];
                    j++;
                }
            }
            for(int i=0;i<j;i++){
                System.out.print(a[i]+" ");
                System.out.println();
            }
            System.out.println("Length= "+j);
        }

    }
}

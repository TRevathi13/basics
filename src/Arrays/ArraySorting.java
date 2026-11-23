package Arrays;

import java.util.Scanner;

public class ArraySorting {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int[] a=new int[n];
            for(int i=0;i<n;i++) a[i]=sc.nextInt();

            boolean issorted=true;
            for(int i=0;i<n-1;i++){
                if(a[i]>a[i+1]){
                    issorted=false;
                    break;
                }
            }
            if(issorted)
                System.out.println("sorted");
            else
                System.out.println("not sorted");
        }
    }
}

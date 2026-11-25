package Arrays;

import java.util.Scanner;

public class Find_peak_Element {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] a=new int[n];

        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        boolean peak=false;

        for(int i=0;i<n;i++){
            if(i==0 || a[i]>a[i-1] && i==n-1 || a[i]>a[i+1]){
                System.out.println(a[i]+" ");
                peak=true;
            }
        }
        if(!peak){
            System.out.println("-1");
        }
    }
}

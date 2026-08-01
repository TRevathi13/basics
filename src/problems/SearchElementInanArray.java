package problems;

import java.util.Scanner;

public class SearchElementInanArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int key=sc.nextInt();
            int[] a=new int[n];

            for(int i=0;i<n;i++){
                a[i]=sc.nextInt();
            }
            boolean isfound=false;
            for(int i=0;i<n;i++){
                if(key==a[i]){
                    isfound=true;
                    break;
                }
            }

            if(isfound) System.out.println("YES");
            else System.out.println("NO");

        }
    }
}

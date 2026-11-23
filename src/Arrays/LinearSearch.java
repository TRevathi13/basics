package Arrays;

import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int key=sc.nextInt();
        int[] a=new int[n];
        int i;
        boolean isfound=true;
        for(i=0;i<n;i++) a[i]=sc.nextInt();
        for(i=0;i<n;i++){
            if(a[i]==key){
                System.out.println("found at index of "+ i);
                isfound=true;
                break;
            }
        }
        if(!isfound) System.out.println("not found");

    }
}

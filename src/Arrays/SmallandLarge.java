package Arrays;

import java.util.Scanner;

public class SmallandLarge {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] a={1, 2, -33, 80, 67, 99};

        /*int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;*/
        int max=a[0];
        int min=a[0];

        for(int i=1;i<=a.length-1;i++){
            if(a[i]>max){
                max=a[i];
            }
            if(a[i]<min){
                min=a[i];
            }
        }
        System.out.println(max+ " "+ min);
    }
}

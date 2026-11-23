package Arrays;

import java.util.Scanner;

public class SecondLarge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = {10, 45, 20, 80, 35};
        int n = a.length;

        int first=a[0];
        int secondLarge=Integer.MIN_VALUE;

        for(int i=1;i<n;i++){
            if(a[i]>first){
                secondLarge=first;
                first=a[i];
            }
            else if(a[i]>secondLarge && a[i]!=first){
                secondLarge=a[i];
            }
        }
        System.out.println(secondLarge);
    }
}

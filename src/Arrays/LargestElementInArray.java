package Arrays;

import java.util.Scanner;

public class LargestElementInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a ={10, 45, 20, 80, 35};
        int n = a.length;
        int max=a[0];
        for(int i=0;i<n;i++)
            if(a[i]>max)
                max=a[i];
        System.out.println(max);
    }
}

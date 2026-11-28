package Arrays;

import java.util.Scanner;

public class FindSmallestNumberInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a ={10, 45, 20, 80, 35};
        int n = a.length;
        int min=a[0];
        for(int i=0;i<n;i++)
            if(a[i]<min)
                min=a[i];
        System.out.println(min);
    }

}

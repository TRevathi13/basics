package Arrays;

import java.util.Scanner;

public class secondSmall {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = {10, 45, 20, 80, 35};
        int n = a.length;

        int firstsmall = a[0];
        int secondsmall = Integer.MAX_VALUE;

        for (int i = 1; i < n; i++) {
            if (a[i] < firstsmall) {
                secondsmall = firstsmall;
                firstsmall = a[i];
            } else if (a[i] < secondsmall && a[i] != firstsmall){
                secondsmall = a[i];
            }
        }
        System.out.println(secondsmall);
    }

}


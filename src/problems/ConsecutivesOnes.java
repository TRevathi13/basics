package problems;

import java.util.Scanner;

public class ConsecutivesOnes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();

            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            int count=0;
            int maxCount=0;
            for(int i=0;i<n;i++){
                if(a[i]==1){
                    count++;
                    maxCount=Math.max(count, maxCount);
                }else{
                    count=0;
                }
            }
            System.out.println(maxCount);
        }
    }
}

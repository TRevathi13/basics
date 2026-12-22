package Arrays;

import java.util.Scanner;

public class Find_minimum_jumps {
public static int minimumJumps(int[] arr, int n) {
    if (n <= 1) return 0;
    if (arr[0] == 0) return -1;

    int jumps = 0;
    int farthest = 0;
    int currentEnd = 0;

    for (int i = 0; i < n - 1; i++) {
        farthest = Math.max(farthest, i + arr[i]);
        if (i == currentEnd) {
            jumps++;
            currentEnd = farthest;
            if (currentEnd <= i)
                        return -1;
            if (currentEnd >= n - 1)
                        return jumps;
                }
            }

            return -1;
        }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();

            int[] arr=new int[n];
            for(int i=0;i<n;i++){
                arr[i]=sc.nextInt();
            }
            System.out.println(minimumJumps(arr,n));
        }
    }

}

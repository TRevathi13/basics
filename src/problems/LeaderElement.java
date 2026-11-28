package problems;

import java.util.ArrayList;
import java.util.Scanner;

public class LeaderElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            ArrayList<Integer> leaders=new ArrayList<>();
            int maxright=a[n-1];
            leaders.add(maxright);
            for(int i=n-2;i<=0;i--){
                if(a[i]>=maxright){
                    leaders.add(a[i]);
                    maxright=Math.max(maxright, a[i]);
                }
            }
            for(int i=leaders.size()-1;i>=0;i--)
                System.out.println(leaders.get(i)+" ");
        }
    }
}

package problems;

import java.util.HashMap;
import java.util.Scanner;

public class equalElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();

            HashMap<Integer, Integer> map=new HashMap<>();
            int maxfreq=0;
            for(int i=0;i<n;i++){
                int x=sc.nextInt();
                map.put(x, map.getOrDefault(x,0)+1);
                maxfreq=Math.max(maxfreq, map.get(x));
            }
            System.out.println(n-maxfreq);
        }
    }

}

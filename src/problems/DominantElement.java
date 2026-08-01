package problems;

import java.util.HashMap;
import java.util.Scanner;

public class DominantElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();

            HashMap<Integer, Integer> map=new HashMap<>();
            for(int i=0;i<n;i++) {
                int x = sc.nextInt();
                map.put(x, map.getOrDefault(x, 0)+1);
            }
            int maxfreq=0;
            int countmax=0;

            for(int freq: map.values()){
                if(freq>maxfreq){
                    maxfreq=freq;
                    countmax=1;
                }else if(freq==maxfreq){
                    countmax++;
                }
            }
            if(countmax==1){
                System.out.println("YES");
            }else{
                System.out.println("NO");
            }

        }
    }
}

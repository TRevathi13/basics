package problems;

import java.util.HashMap;
import java.util.Scanner;

public class Lapindromes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {

            String s=sc.next();
            int n=s.length();
            String s1, s2;
            if(n%2==0){
                s1=s.substring(0,n/2);
                s2=s.substring(n/2);
            }else{
                s1=s.substring(0,n/2);
                s2=s.substring(n/2+1);
            }
            HashMap<Character, Integer> map1=new HashMap<>();
            HashMap<Character, Integer> map2=new HashMap<>();
            for(char ch: s1.toCharArray()){
                map1.put(ch, map1.getOrDefault(ch, 0)+1);
            }
            for(char ch: s2.toCharArray()){
                map2.put(ch, map2.getOrDefault(ch, 0)+1);
            }

            if(map1.equals(map2)){
                System.out.println("YES");
            }else{
                System.out.println("NO");
            }




        }
    }
}

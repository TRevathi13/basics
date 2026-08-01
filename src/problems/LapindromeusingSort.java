package problems;

import java.util.*;


public class LapindromeusingSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {

            String s = sc.next();
            int n = s.length();
            String s1, s2;
            if(n%2==0){
                s1=s.substring(0,n/2);
                s2=s.substring(n/2);
            }else{
                s1=s.substring(0,n/2);
                s2=s.substring(n/2+1);
            }

            char ch1[]=s1.toCharArray();
            char ch2[]=s2.toCharArray();

            Arrays.sort(ch1);
            Arrays.sort(ch2);

            boolean same=true;
            for(int i=0;i<ch1.length;i++){
                if(ch1[i]!=ch2[i]){
                    same=false;
                    break;
                }
            }
            if(same){
                System.out.println("YES");
            }else{
                System.out.println("NO");
            }
        }
    }
}

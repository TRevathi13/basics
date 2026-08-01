package problems;

import java.util.Scanner;

public class lapindromeusingfrequencies {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {

            String s = sc.next();
            int n = s.length();

            int freq1[]=new int[26];
            int freq2[]=new int[26];


            if(n%2==0){
                for(int i=0;i<n/2;i++){
                    freq1[s.charAt(i)-'a']++;
                }
                for(int i=n/2;i<n;i++){
                    freq2[s.charAt(i)-'a']++;
                }
            }
            else{
                for(int i=0;i<n/2;i++){
                    freq1[s.charAt(i)-'a']++;
                }
                for(int i=n/2+1;i<n;i++){
                    freq2[s.charAt(i)-'a']++;
                }
            }
            boolean same=true;

            for(int i=0;i<26;i++){
                if(freq1[i]!=freq2[i]){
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

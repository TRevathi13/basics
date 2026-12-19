package Strings;

import java.util.Scanner;

public class Lapindrome {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        sc.nextLine();
        while(t-->0){
            String s=sc.next();
            int n=s.length();

            int[] freq1=new int[26];
            int[] freq2=new int[26];

            for(int i=0;i<n/2;i++){
                freq1[s.charAt(i)-'a']++;
            }
            for(int i=(n+1)/2;i<n;i++){
                freq2[s.charAt(i)-'a']++;
            }
            boolean islapi=true;

            for(int i=0;i<n;i++){
                if(freq1[i]!=freq2[i]){
                    islapi = false;
                    break;

                }
            }
            if(islapi){
                System.out.println("Yes");
            }else{
                System.out.println("no");
            }
        }
    }
}

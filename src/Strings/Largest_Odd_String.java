package Strings;

import java.util.Scanner;

public class Largest_Odd_String {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        sc.nextLine();
        while(t-->0){
            String s=sc.nextLine();
            StringBuilder res=new StringBuilder();

            for(int i=s.length()-1;i>=0;i--){
                int n=s.charAt(i)-'0';
                if(n%2!=0){
                    res.append(s.substring(0,i+1));
                    break;
                }
            }
            System.out.println(res);
        }
    }

}

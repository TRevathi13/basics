package Strings;

import java.util.Scanner;

public class Count_Upper_LowerCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while (t-- > 0) {
            String s = sc.nextLine();
            int upper=0;
            int lower=0;

            for(int i=0;i<s.length();i++){
                char ch=s.charAt(i);
                if(ch>='A' && ch<='Z'){
                    upper++;
                }else if(ch>='a' && ch<='z'){
                    lower++;
                }
            }
            System.out.println(upper+" "+lower);
        }
    }
}

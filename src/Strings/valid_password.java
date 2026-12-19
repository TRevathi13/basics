package Strings;

import java.util.Scanner;

public class valid_password{
    public static boolean check(String s){
        int n=s.length();
        if(s.length()<10){
            System.out.println("No");
        }
        boolean lower=false;
        boolean digit=false;
        boolean upper=false;
        boolean special=false;

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch>='a' && ch<='z'){
                lower=true;
            }
            if(i>0 && i<n-2){
                if(ch>='0' && ch<='9'){
                    digit=true;
                }
                if(ch>='A' && ch<='Z'){
                    upper=true;
                }
                if(ch=='@'|| ch=='#' || ch=='%'||ch=='&'||ch=='?'){
                    special=true;
                }
            }

        }
        if(lower && digit && upper && special){
            return true;
        }else{
            return false;
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        sc.nextLine();
        while(t-->0){
            String s=sc.next();
            System.out.println(check(s));
        }
    }
}

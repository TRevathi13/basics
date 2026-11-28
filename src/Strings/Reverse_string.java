package Strings;

import java.util.Scanner;

public class Reverse_string {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();

        while (t-- > 0) {
            String s = sc.nextLine();
            /*StringBuilder res=new StringBuilder();
            for(int i=s.length()-1;i>=0;i--){
                char ch=s.charAt(i);
                res.append(ch);
            }
            System.out.println(res);*/

            /*String rev="";

            for(int i=s.length()-1;i>=0;i--){
                rev=rev+s.charAt(i);
            }
            System.out.println(rev);*/

            StringBuilder res=new StringBuilder(s);
            System.out.println(res.reverse());
        }
    }
}

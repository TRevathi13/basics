package Strings;

import java.util.Scanner;

public class Conver_String_to_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        sc.nextLine();
        while (t-- > 0) {
            String s = sc.nextLine();


            long num=0;
            for(int i=0;i<s.length();i++){
                int a=s.charAt(i)-'0';
                num=num*10+a;
            }
            System.out.println(num);
        }

    }
}

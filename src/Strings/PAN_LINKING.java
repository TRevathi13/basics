package Strings;

import java.util.Scanner;

public class PAN_LINKING {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        sc.nextLine();
        while (t-- > 0) {
            String s = sc.nextLine();
            int n=s.length();

            if(n==1){
                System.out.println(n);
                continue;
            }
            int res=(s.charAt(n-2)-'0')*10+(s.charAt(n-1)-'0');
            System.out.println(res%20);
        }
    }
}

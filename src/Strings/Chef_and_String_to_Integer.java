package Strings;

import java.util.Scanner;

public class Chef_and_String_to_Integer {
    static int mystring(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        int i = 0;
        int n = s.length();

        if (i < n && s.charAt(i) == ' ') {
            i++;
        }
        if (i == n) return 0;
        int sign = 1;
        if (i < n && s.charAt(i) == '-') {
            sign = -1;
            i++;
        } else if (i < n && s.charAt(i) == '+') {
            i++;
        }

        long num = 0;
        while (i < n && Character.isDigit(s.charAt(i))) {
            int d= s.charAt(i) - '0';
            num = num * 10 + d;

            if (sign == 1 && num > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }
            if (sign == -1 && -num < Integer.MIN_VALUE) {
                return Integer.MIN_VALUE;
            }
            i++;
        }
        return (int) (sign*num);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        sc.nextLine();
        while (t-- > 0) {
            String s = sc.nextLine();
            System.out.println(mystring(s));

        }
    }
}


package Strings;

import java.util.Scanner;

public class Longest_common_prefix {

    static String longestcommonprefix(String[] str) {

        if (str == null || str.length == 0) {
            return "";
        }

        String prefix = str[0];

        for (int i = 1; i < str.length; i++) {

            int pos = 0;

            int limit = Math.min(prefix.length(), str[i].length());

            for (int j = 0; j < limit; j++) {

                if (prefix.charAt(j) != str[i].charAt(j)) {
                    break;
                }

                pos++;
            }

            prefix = prefix.substring(0, pos);

            if (prefix.length() == 0) {
                return "";
            }
        }

        return prefix;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            sc.nextLine();

            String[] str = new String[n];

            for (int i = 0; i < n; i++) {
                str[i] = sc.nextLine();
            }

            System.out.println(longestcommonprefix(str));
        }

        sc.close();
    }
}

package Strings;

import java.util.Scanner;

public class convert_lowercase_to_uppercase {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int t = sc.nextInt();
            sc.nextLine();
            while (t-- > 0) {
                String s = sc.nextLine();

                 String upper="";
                /*StringBuilder res = new StringBuilder();*/

                for (int i = 0; i < s.length(); i++) {
                    char ch = s.charAt(i);
                    if (ch >= 'a' && ch <= 'z') {
                        ch = (char) (ch - 32);
                    }
                    upper=upper+ch;
                    /*res.append(ch);*/

                }
                System.out.println(upper);
                /*System.out.println(res);*/
            }
        }
    }


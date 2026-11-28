package Strings;

import java.util.Scanner;

public class Count_digits_Alpha_special {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while (t-- > 0) {
            String s = sc.nextLine();

            int alpha=0;
            int digits=0;
            int special=0;

            for(int i=0;i<s.length();i++){
                char ch=s.charAt(i);

                if(ch>='a' && ch<='z' || ch>='A' && ch<='Z'){
                    alpha++;
                }
                else if(ch>='0' && ch<='9'){
                    digits++;
                }
                else {
                    special++;
                }
            }
            System.out.println(alpha+" "+digits+" "+special);
        }
    }
}

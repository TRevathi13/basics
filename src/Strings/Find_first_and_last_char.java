package Strings;

import java.util.Scanner;

public class Find_first_and_last_char {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while (t-- > 0) {
            String s = sc.nextLine();

            if(s.length()==0 || s==null){
                System.out.println("String is Empty");
            }
            else{
                System.out.println(s.charAt(0));
                System.out.println(s.charAt(s.length()-1));
            }
        }
    }
}

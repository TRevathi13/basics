package Strings;

import java.util.Scanner;

public class Remove_Spaces_between_words {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while (t-- > 0) {
            String s = sc.nextLine();

            StringBuilder res=new StringBuilder();
            for(int i=0;i<s.length();i++){
                char ch=s.charAt(i);
                if(ch!=' '){
                    res.append(ch);
                }
            }
            System.out.println(res);

        }
    }
}

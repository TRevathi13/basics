package Strings;

import java.util.Scanner;

public class remove_dupicate_characters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while (t-- > 0) {
            String s = sc.nextLine();
            StringBuilder res=new StringBuilder();
            for(int i=0;i<s.length();i++){
                char ch=s.charAt(i);
                if(res.indexOf(String.valueOf(ch))==-1){
                    res.append(ch);
                }
            }
            System.out.println(res);
        }
    }
}

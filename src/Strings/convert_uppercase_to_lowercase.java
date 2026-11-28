package Strings;

import java.util.Scanner;

public class convert_uppercase_to_lowercase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while (t-- > 0) {
            String s = sc.nextLine();

           /* String lower="";*/
            StringBuilder res=new StringBuilder();

            for(int i=0;i<s.length();i++){
                char ch=s.charAt(i);
                if(ch>='A' && ch<='Z'){
                    ch=(char)(ch+32);
                }
                /*lower=lower+ch;*/
                res.append(res);

            }
            /*System.out.println(lower);*/
            System.out.println(res);
        }
    }
}

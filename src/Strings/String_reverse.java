package Strings;

import java.util.Scanner;

public class String_reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        sc.nextLine();
        while (t-- > 0) {
            String s = sc.nextLine();
            String[] words=s.split("\\s+");
            StringBuilder res=new StringBuilder();

            for(int i=words.length-1;i>=0;i--){
                res.append(words[i]+" ");

                /*if(i<words.length-1){
                    res.append(" ");
                }*/
            }
            System.out.println(res);

        }
    }
}

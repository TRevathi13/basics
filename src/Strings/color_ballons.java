package Strings;

import java.util.Scanner;

public class color_ballons {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while (t-- > 0) {
            String s = sc.nextLine();
            int a=0;
            int b=0;

            for(int i=0;i<s.length();i++){
                if(s.charAt(i)=='a'){
                    a+=1;
                }else{
                    b+=1;
                }
            }
            int min=Math.min(a,b);
            System.out.println(min);
        }
    }
}

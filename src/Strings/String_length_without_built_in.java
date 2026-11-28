package Strings;

import java.util.Scanner;

public class String_length_without_built_in {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        sc.nextLine();
        while(t-->0){
            String s=sc.nextLine();
            int count=0;

            for(int i=0;i<s.length();i++){
                char ch=s.charAt(i);
                count++;
            }
            System.out.println(count);
        }
    }
}

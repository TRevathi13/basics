package Strings;

import java.util.Scanner;

public class Count_vowels_and_consonats {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while (t-- > 0) {
            String s = sc.nextLine();
            int vowels=0;
            int consonant=0;
            for(int i=0;i<s.length();i++){

                /*char ch=s.charAt(i);


                if(ch=='A' || ch=='E'|| ch=='I'||ch=='O'||ch=='U' || ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){*/
                 char ch=Character.toLowerCase(s.charAt(i));
                if(ch>='a' && ch<='z'){
                    vowels++;
                }else{
                    consonant++;
                }
            }
            System.out.println(vowels+" "+consonant);
        }
    }
}

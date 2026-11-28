package Strings;

import java.util.Scanner;

public class Count_words_in_string {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while (t-- > 0) {
            String s = sc.nextLine();
            String words[]=s.trim().split("\\s+");
            int count=0;

            if(!s.trim().isEmpty()){
                for(int i=0;i<words.length;i++) {
                    String word = words[i];
                    count++;
                }
            }
            System.out.println(count);
        }
    }
}

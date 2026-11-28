package Strings;

import java.util.Scanner;

public class Find_Largest_Word {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while (t-- > 0) {
            String s = sc.nextLine();
            String words[]=s.trim().split("\\s+");
            String max=words[0];

            for(int i=1;i<words.length;i++){
                if(words[i].length()>max.length()){
                    max=words[i];
                }
            }
            System.out.println(max+" "+max.length());
        }
    }
}

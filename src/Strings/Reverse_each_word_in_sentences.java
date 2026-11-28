package Strings;

import java.util.Scanner;

public class Reverse_each_word_in_sentences {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while (t-- > 0) {
            String s = sc.nextLine();

            String words[]=s.split("\\s+");

            StringBuilder res=new StringBuilder();
            for(int i=0;i< words.length;i++){
                String word=words[i];
                for(int j= word.length()-1;j>=0;j--){
                    res.append(word.charAt(j));
                }
                if(i< words.length-1){
                    res.append(" ");
                }
            }
            System.out.println(res);

        }
    }
}

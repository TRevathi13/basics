package Strings;

import java.util.Scanner;

public class Blobby_volley_scores {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while (t-- > 0) {
            String s = sc.nextLine();
            int a=0;
            int b=0;

            char server='A';
            for(int i=0;i<s.length();i++){
                char winner=s.charAt(i);

                if(server==winner){
                    if(winner=='A'){
                        a+=1;
                    }else{
                        b+=1;
                    }
                }else{
                    server=winner;
                }
            }
            System.out.println(a+" "+b);
        }
    }
}

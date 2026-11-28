package Strings;

import java.util.Scanner;

public class duplicate_characters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while (t-- > 0) {
            String s = sc.nextLine();

            boolean visited[]=new boolean[s.length()];

            for(int i=0;i<s.length();i++){
                if(visited[i]){
                    continue;
                }
                int count=1;
                for(int j=i+1;j<s.length();j++){
                    if(s.charAt(i)==s.charAt(j)){
                        count++;
                    }
                }
                if(count>1){
                    System.out.println(s.charAt(i)+" "+count);
                }
            }
        }
    }
}

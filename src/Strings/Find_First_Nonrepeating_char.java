package Strings;

import java.util.Scanner;

public class Find_First_Nonrepeating_char {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while (t-- > 0) {
            String s = sc.nextLine();

            boolean found=false;
            for(int i=0;i<s.length();i++){
                int count=0;
                for(int j=0;j<s.length();j++){
                    if(s.charAt(i)==s.charAt(j)){
                        count++;
                    }
                }
                if(count==1){
                    System.out.println(s.charAt(i));
                    found=true;
                    break;
                }
            }
            if(!found){
                System.out.println("no repeating character");
            }
        }
    }
}

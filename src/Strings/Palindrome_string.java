package Strings;

import java.util.Scanner;

public class Palindrome_string {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while (t-- > 0) {
            String s = sc.nextLine();


            /*String rev="";
            for(int i=s.length()-1;i>=0;i--){
                rev=rev+s.charAt(i);
            }
            if(rev.equals(s)){
                System.out.println("palindrome");
            }else{
                System.out.println("not palindrome");
            }*/
            int left=0;
            int right=s.length()-1;
            boolean ispalindrome=true;
            while(left<right){
                if(s.charAt(left)!=s.charAt(right)){
                    ispalindrome=false;
                    break;
                }
                left++;
                right--;
            }
            String res=ispalindrome?"palin":"not palindrome";
            System.out.println(res);
        }
    }
}

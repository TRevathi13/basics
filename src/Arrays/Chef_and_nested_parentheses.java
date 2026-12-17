package Arrays;

import java.util.Scanner;

public class Chef_and_nested_parentheses {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        sc.nextLine();
        while(t-->0){
            String s=sc.next();
            int maxdepth=0;
            int currdepth=0;
            for(int i=0;i<s.length();i++){
                if(s.charAt(i)=='('){
                    currdepth++;
                } else if (s.charAt(i)==')') {
                    currdepth--;
                }
                maxdepth = Math.max(currdepth,maxdepth);
            }
            System.out.println(maxdepth);
        }
    }
}

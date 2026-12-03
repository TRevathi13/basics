package Strings;

import java.util.Scanner;

public class Convert_Into_Titl_Case {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while (t-- > 0) {
            String s = sc.nextLine();
            StringBuilder res = new StringBuilder();

            String[] words=s.split(" ");

            for(int i=0;i<words.length;i++){
                String temp=words[i];

                boolean isacronym=true;
                for(int j=0;j<temp.length();j++){
                    if(!Character.isUpperCase(temp.charAt(j))){
                        isacronym=false;
                        break;
                    }
                    if(isacronym){
                        res.append(temp);
                    }else{
                        res.append(Character.toLowerCase(temp.charAt(0))+temp.substring(1).toLowerCase());
                    }
                    while(i<words.length-1){
                        res.append(" ");
                    }
                    System.out.println(res);
                }
            }
        }

    }
}

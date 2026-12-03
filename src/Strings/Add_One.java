package Strings;

import java.util.Scanner;

public class Add_One {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int t=sc.nextInt();
        sc.nextLine();
        while(t-->0){
            String s=sc.nextLine();
            char[] arr=s.toCharArray();

            int i=arr.length-1;
            while(i>=0 && arr[i]=='9'){
                arr[i]='0';
                i--;
            }
            if(i>=0){
                arr[i]++;
                System.out.println(arr);
            }else{
                System.out.println("1"+ new String(arr));
            }
        }
    }
}

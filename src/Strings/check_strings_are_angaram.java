package Strings;

import java.util.Scanner;
import java.util.Arrays;

public class check_strings_are_angaram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while (t-- > 0) {
            String s1 = sc.nextLine();
            String s2 = sc.nextLine();

            char[] arr1=s1.toCharArray();
            char[] arr2=s2.toCharArray();

            Arrays.sort(arr1);
            Arrays.sort(arr2);
            boolean isAnagram=true;
            if(arr1.length!=arr2.length){
                isAnagram=false;
            }

            for(int i=0;i<arr1.length;i++){
                if(arr1[i]!=arr2[i]){
                    isAnagram=false;
                }
            }

            if(isAnagram){
                System.out.println("anagram");
            }else{
                System.out.println("not angram");
            }
        }
    }
}

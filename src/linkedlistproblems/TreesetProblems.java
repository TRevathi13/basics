package linkedlistproblems;

import java.util.TreeSet;

public class TreesetProblems {
    public static void main(String[] args) {
        TreeSet<Integer> tset=new TreeSet<>();
        System.out.println(tset.isEmpty());
        tset.add(10);
        tset.add(10);
        tset.add(15);
        tset.add(45);
        System.out.println(tset);
        System.out.println(tset.size());
        System.out.println(tset.contains(15));
        System.out.println(tset.remove(10));
        System.out.println(tset.remove(45));
        System.out.println(tset);
    }
}

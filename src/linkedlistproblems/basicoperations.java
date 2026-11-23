package linkedlistproblems;

import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Scanner;

public class basicoperations {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        LinkedList<Integer> ll=new LinkedList<>();

        ll.offer(10);
        ll.offer(5);
        ll.offer(1);
        System.out.println(ll);
        ll.addFirst(55);
        ll.addLast(95);
        System.out.println(ll);
        System.out.println(ll.remove(0));
        System.out.println(ll.getFirst());
        System.out.println(ll.getLast());
        System.out.println(ll.size());
        System.out.println(ll.contains(100));
        System.out.println(ll.isEmpty());
        System.out.println(ll);
        System.out.println(ll.set(2,15));
        System.out.println(ll);



    }

    public static class LinkedHassetProblems {
        public static void main(String[] args) {
            LinkedHashSet<Integer> lhs=new LinkedHashSet<>();
            lhs.add(9);
            lhs.add(66);
            lhs.add(45);
            lhs.add(78);
            lhs.add(9);
            System.out.println(lhs);
            System.out.println(lhs.size());
            System.out.println(lhs.reversed());
            System.out.println(lhs.remove(6));
            System.out.println(lhs.contains(13));
            System.out.println(lhs.remove(45));
            System.out.println(lhs.remove(78));
            System.out.println(lhs.isEmpty());
            System.out.println(lhs);
        }
    }
}

package linkedlistproblems;

import java.util.HashSet;

public class setproblems {
    public static void main(String[] args) {

        HashSet<Integer> set=new HashSet<>();
        set.add(1);
        set.add(2);
        set.add(2);
        set.add(1);
        set.add(null);
        System.out.println(set);
        System.out.println(set.size());
        System.out.println(set.contains(2));
        System.out.println(set.remove(1));
        System.out.println(set.remove(0));
        System.out.println(set.isEmpty());





    }
}

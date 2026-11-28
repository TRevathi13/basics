package MapCollection;

import java.util.HashMap;

public class hasmapproblems {
    public static void main(String[] args) {
        HashMap<Integer, String> hm=new HashMap<>();

        hm.put(101,"Revathi");
        hm.put(102, "Vickky");
        hm.put(78,"venny");
        System.out.println(hm);
        System.out.println(hm.get(78));
        System.out.println(hm.put(null,"lucky"));
        System.out.println(hm);
        System.out.println(hm.put(null,"cherry"));
        System.out.println(hm);
        System.out.println(hm.put(101,"renu"));
        hm.put(104,null);
        hm.put(105,null);
        System.out.println(hm);
        System.out.println(hm.size());
        System.out.println(hm.containsKey(107));
        System.out.println(hm.containsValue("renu"));
    }
}

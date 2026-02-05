package set;

import java.util.HashSet;
import java.util.Set;

public class UniqueElements {
    public static void main(String[] args) {
        Set<String> names = new HashSet<>();

        names.add("Apple");
        names.add("Banana");
        names.add("Apple");
        names.add("Orange");

        System.out.println(names);
    }
}


package set;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RemoveDuplicates {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();

        list.add("A");
        list.add("B");
        list.add("A");
        list.add("C");

        Set<String> unique = new HashSet<>(list);

        System.out.println(unique);
    }
}

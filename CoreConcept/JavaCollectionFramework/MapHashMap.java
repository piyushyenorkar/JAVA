package CoreConcept.JavaCollectionFramework;

import java.util.HashMap;
import java.util.Map;

public class MapHashMap {
    public static void main(String[] args) {
        Map<Integer, String> students = new HashMap<>();

        students.put(101, "Dobaa");
        students.put(102, "Debss");
        students.put(103, "Debaa");
        students.put(102, "Dobuu"); // replace Debss

        System.out.println(students.get(101));
        System.out.println(students.containsKey(103));
        System.out.println(students.size());

        for (Map.Entry<Integer, String> entry : students.entrySet()){
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

    }
}

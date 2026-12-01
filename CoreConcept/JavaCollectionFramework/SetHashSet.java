package CoreConcept.JavaCollectionFramework;

import java.util.HashSet;
import java.util.Set;

public class SetHashSet {
    public static void main(String[] args) {
        Set<String> courses = new HashSet<>();

        System.out.println(courses.add("java"));
        System.out.println(courses.add("python"));
        System.out.println(courses.add("java"));

        System.out.println("Set: " + courses);
        System.out.println("Contains java? " + courses.contains("java"));
        System.out.println("Count: " + courses.size());
    }
}

package CoreConcept.JavaCollectionFramework;

import java.util.ArrayList;
import java.util.List;
public class ArrayListt {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        //String, Integer, Boolean, Byte, Short, Character, Float, Long, Double, etc in <> are wrapper classes
        names.add("Asha");
        names.add("Rahul");
        names.add("Meera");
        names.add("Asha");//Duplicate is allowed
        
        System.out.println(names);
        System.out.println("First: " + names.get(0));
        System.out.println("Size: " + names.size());

        names.set(1, "Rohan");
        names.remove("Meera");
        System.out.println(names);
        System.out.println("Has Asha? " + names.contains("Asha"));
    }
}


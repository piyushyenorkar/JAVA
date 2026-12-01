package CoreConcept.JavaCollectionFramework;

import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

public class Iteratorr {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Asha");
        names.add("Rahul");
        names.add("Meera");
        names.add("Asha");

        Iterator<String> iterator = names.iterator();
        while(iterator.hasNext()){
            String name = iterator.next();
            System.out.println(name);
        }
    }
}

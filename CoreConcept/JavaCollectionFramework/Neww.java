package CoreConcept.JavaCollectionFramework;

import java.util.List;
import java.util.stream.Collectors;
public class Neww {
    public static void main(String[] args) {
        List<String> names = List.of("piyush", "debas", "sassin");
        List<String> nameStartingWithA = names.stream()
        .filter( name -> name.startsWith("A"))
        .sorted()
        .collect(Collectors.toList());

        System.out.println(nameStartingWithA);
    }
}

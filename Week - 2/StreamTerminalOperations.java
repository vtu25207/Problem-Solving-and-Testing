import java.util.*;
import java.util.stream.Collectors;

public class StreamTerminalOperations{
    public static void main(String[] args){

        List<String> names = Arrays.asList(
                "Ram", "Chandra", "Shiva",
                "Shankar", "Sooraj", "Shesh"
        );

        System.out.println("forEach:");
        names.stream().forEach(name -> System.out.println(name));

        System.out.println("\ncollect:");
        List<String> sNames = names.stream()
                .filter(name -> name.startsWith("S"))
                .collect(Collectors.toList());
        System.out.println(sNames);

        System.out.println("\nreduce:");
        String result = names.stream()
                .reduce("", (a, b) -> a + " " + b);
        System.out.println(result.trim());

        System.out.println("\ncount:");
        System.out.println(names.stream().count());

        System.out.println("\nfindFirst:");
        names.stream().findFirst()
                .ifPresent(name -> System.out.println(name));

        System.out.println("\nallMatch:");
        System.out.println(
                names.stream().allMatch(name -> name.startsWith("S"))
        );

        System.out.println("\nanyMatch:");
        System.out.println(
                names.stream().anyMatch(name -> name.startsWith("S"))
        );
    }
}

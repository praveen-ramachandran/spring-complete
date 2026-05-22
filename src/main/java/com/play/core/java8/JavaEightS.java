package com.play.core.java8;

import javax.persistence.criteria.CriteriaBuilder;
import java.util.*;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class JavaEightS {
    public static  void playFilter(){
        List<Integer> input = new ArrayList<>();
        input.add(1);
        input.add(null);
        input.add(2);
        input.add(null);

        List<Integer> input3 =
                input.stream()
                        .filter(o -> o != null)
                        .filter(o -> o > 1)
                        .collect(Collectors.toList());

//        Optional<List<Integer>> input2 = new ArrayList<>();
        input3.stream().forEach(i -> System.out.println("- "+i));
        OptionalInt optI = null;
        System.out.println(optI);


        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;



        Function<String,String> caps = (s -> s.toUpperCase(Locale.ROOT));
        System.out.println(caps.apply("tom"));

        String test = "hi";
        Supplier<String> supp = () -> test.toUpperCase();
        System.out.println(supp.get());

        Consumer<String> consu = (c -> System.out.println(c));
        consu.accept("harry");



        List<Worker> workers = Arrays.asList(
                new Worker("John", "Sales", 30000),
                new Worker("Alice", "Sales", 40000),
                new Worker("Bob", "HR", 35000),
                new Worker("Diana", "HR", 45000),
                new Worker("Ethan", "IT", 50000),
                new Worker("Nancy", "IT", 40000)
        );

        Map<String,String> drilledmap5 = workers.stream().
                collect(Collectors.groupingBy(Worker:: getDepartment,
        Collectors.mapping(Worker::getName,
        Collectors.joining("-")
                        )));
        System.out.println("drilledmap5 -"+drilledmap5);

        Map<String,Optional<Double>> drilledmap4 = workers.stream().
                collect(Collectors.groupingBy(Worker:: getDepartment,
                        Collectors.mapping(Worker::getSalary,
                        Collectors.maxBy(Comparator.naturalOrder())
                        )));

        Map<String,Map<Double,List<Worker>>> drilledmap2 = workers.stream().
                collect(Collectors.groupingBy(Worker:: getDepartment,
                        Collectors.groupingBy(Worker::getSalary)
                ));

        Map<String,Map<Double,List<String>>> drilledmap3 = workers.stream().
                collect(Collectors.groupingBy(Worker:: getDepartment,
                        Collectors.groupingBy(Worker::getSalary,
                        Collectors.mapping(Worker::getName,
                                Collectors.toList())
                )));


        Map<String,List<Worker>> drilledmap1 = workers.stream().
                collect(Collectors.groupingBy(Worker:: getDepartment));



        Map<String, Optional<Worker>> maxSalaryEmployees = workers.stream()
                .collect(Collectors.groupingBy(
                        Worker::getDepartment,
                        Collectors.maxBy(Comparator.comparing(Worker::getSalary))
                ));


        Map<String, List<Worker>> maxSalaryEmployees2 = workers.stream()
                .collect(Collectors.groupingBy(Worker::getDepartment));



        Map<String,Optional<Worker>> map = workers.stream().collect(
                Collectors.groupingBy(Worker::getDepartment,Collectors.minBy(
                        Comparator.comparingDouble(Worker::getSalary)
                        )
                ));
        map.forEach((d, list) -> System.out.println(">>"+d+list));

        Map<String,Double> map2 = workers.stream().filter(e -> e.getSalary() > 1000)
                .collect(Collectors.groupingBy(Worker :: getDepartment
                ,Collectors.summingDouble(Worker:: getSalary)));
        // sal > 1k group by dept and get max
        Map<String,Double> map90 = workers.stream().
                filter(w -> w.getSalary() > 1000).
                collect(Collectors.groupingBy(Worker:: getDepartment,
                Collectors.summingDouble(Worker::getSalary)
                        ));

        map2.forEach(
                (k,v)-> System.out.println("::"+k.toString()+v.toString())
        );

                maxSalaryEmployees.forEach((department, employee) ->
                System.out.println(department + ": " + employee.map(Worker::getName).orElse("No data"))
        );

        List<List<Integer>> listOfLists = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5, 6),
                Arrays.asList(7, 8, 9)
        );

        List<Integer> l3 = listOfLists.stream().flatMap(l -> l.stream()).collect(Collectors.toList());
        l3.forEach(System.out :: println);

        List<PersonType> personTypes = Arrays.asList(
                new PersonType("Alice", Arrays.asList("123-456-7890", "234-567-8901")),
                new PersonType("Bob", Arrays.asList("345-678-9012")),
                new PersonType("Charlie", Arrays.asList("456-789-0123", "567-890-1234", "678-901-2345"))
        );

        List<PersonType> personTypes9 = personTypes.stream(). map(
                        p -> {
                            String con = p.getPhoneNumbers().stream().collect(Collectors.joining(","));
                            return new PersonType(p.getName(),con);
                        }
        ).collect(Collectors.toList());


        List<PersonType> processedPersonTypes = personTypes.stream()
                .map(personType -> {
                    String concatenatedNumbers = String.join(", ", personType.getPhoneNumbers());
                    return new PersonType(personType.getName(), concatenatedNumbers);
                })
                .collect(Collectors.toList());

        List<PersonType> p2 = personTypes.stream().map(personType -> {
            String concat = String.join(" ", personType.getPhoneNumbers());
            return new PersonType(personType.getName(),concat);
                }
        ).collect(Collectors.toList());
        p2.forEach(System.out::println);

        // Print the processed list
        processedPersonTypes.forEach(System.out::println);

    }

    public static void main(String[] args) {
        playFilter();
    }
}

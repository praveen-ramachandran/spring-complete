package com.play.core.java8;

import java.util.*;
import java.util.stream.Collectors;

public class JavaEightScenarioPart3S {
    public static  void playFilter(){
        // Given a list of integers, find the sum of all the even numbers.
        List<Integer> integers = Arrays.asList(1,2,3,4,5,6);
        int sum = integers.stream().collect(Collectors.summingInt(Integer::intValue));

        Optional<Integer> sum2 = integers.stream().max(Comparator.naturalOrder());
        System.out.println(sum);
//        System.out.println(sum2);
        // You have a list of Person objects. Group them by their age.
        List<Person> people = new ArrayList<>();
        Person p1 = new Person("Alice", 30);
        Person p2 = new Person("Bob", 35);
        Person p3 = new Person("Charlie", 30);
        Person p4 = new Person("David", 40);
        Person p5 = new Person("Eve", 35);
        people.add(p1);
        people.add(p2);
        people.add(p3);
        people.add(p4);
        people.add(p5);

        Map<Integer,List<Person>> pMap = people.stream().collect(Collectors.groupingBy(Person :: getAge));
        Map<Integer,String> p2Map = people.stream()
                .collect(
                        Collectors.groupingBy(Person::getAge,
                                Collectors.mapping(Person::getName,
                                        Collectors.joining()
                )));
        System.out.println(pMap);
        System.out.println(p2Map);

        List<Employee> employees = new ArrayList<>();
        Employee e1 = new Employee("Alice", 70000);
        Employee e2 = new Employee("Bob", 80000);
        Employee e3 = new Employee("Charlie", 90000);
        Employee e4 = new Employee("David", 75000);
        Employee e5 = new Employee("Eve", 85000);
        employees.add(e1);
        employees.add(e2);
        employees.add(e3);
        employees.add(e4);
        employees.add(e5);
        Optional<Employee> maxE = employees.stream().collect(Collectors.maxBy(Comparator.comparing(Employee::getSalary)));
        Optional<Double> maxS = employees.stream().
                map(Employee::getSalary).
                max(Comparator.naturalOrder());

        List<Double> maxS78 = employees.stream().
                map(Employee::getSalary).collect(Collectors.toList());

        Map<Boolean, List<Employee>> partitionedByName = employees.stream()
                .collect(Collectors.partitioningBy(e -> e.getName().startsWith("A")));
        System.out.println(partitionedByName);
        // max salary


        // Given a list of strings, produce a single string joined by commas and converted to uppercase.
        List<String> words = Arrays.asList("stream", "java", "api");

        String concat = words.stream().collect(Collectors.joining("a","b","c"));

        List<List<Integer>> listOfLists = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5, 6),
                Arrays.asList(7, 8, 9)
        );

        //  Compute the product of a list of integers.
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        Optional<Integer> avg = numbers.stream().reduce((a, b) -> a*b);

        // sorted
        List<Employee> sorted = employees.stream().sorted(Comparator.comparing(Employee::getName)).collect(Collectors.toList());
        List<Employee> sorted2 = employees.stream().sorted((Comparator.comparing(Employee::getName).reversed())).collect(Collectors.toList());

        // convert string to integer
        List<String> numberStrings = Arrays.asList("1", "2", "3", "4", "5");
        List<Integer> numI = numberStrings.stream().map(Integer::parseInt).collect(Collectors.toList());
        System.out.println(numI);

        //  Limit and Skip
        List<Integer> numbers2 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20);

        // string concat
        List<String> names = Arrays.asList("John", "Jane", "Jake");
        System.out.println(names.stream().collect(Collectors.joining("_","--",".")));


        List<String> names2 = names.stream().skip(2).limit(1).collect(Collectors.toList());
        System.out.println(names2);

        // Optional and Find Operations

        // any many none
        System.out.println(names.stream().anyMatch(n -> n.startsWith("A")));
        System.out.println(names.stream().noneMatch(n -> n.length() > 9));
        System.out.println(names.stream().allMatch(o -> o.endsWith("e")));

        //  Peeking into a Stream
        List<Integer> numbersP = Arrays.asList(1, 2, 3, 4, 5);
        // Counting with Filtering
        int count = (int)numbersP.stream().filter(i -> i >6).count();

    }

    public static void main(String[] args) {
        playFilter();
    }
}

package com.play.core.java8;

import java.util.*;
import java.util.stream.Collectors;

public class JavaEightScenariosS {
    public static  void playFilter(){
        // Given a list of integers, find the sum of all the even numbers.
        List<Integer> integers = Arrays.asList(1,2,3,4,5,6);

        int evensum = integers.stream().filter(
                i -> (i%2 ==0)).mapToInt(Integer::intValue).sum();
        System.out.println(evensum);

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

        Map<Integer,List<Person>> ageGroup = people.stream().collect(Collectors.groupingBy(Person::getAge));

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

        Optional<Employee> emp = employees.stream().max(Comparator.comparingDouble(Employee::getSalary));

        Optional<Employee> emp2 = employees.stream().min(Comparator.comparingDouble(Employee::getSalary));

        // Given a list of strings, produce a single string joined by commas and converted to uppercase.
        List<String> words = Arrays.asList("stream", "java", "api");
        String result = words.stream().collect(Collectors.joining(",","Hey - ","."));
        System.out.println(result);

        boolean b1 = e1.getSalary() > e2.getSalary();

        List<List<Integer>> listOfLists = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5, 6),
                Arrays.asList(7, 8, 9)
        );

        List<Integer> flatList2 = listOfLists.stream().flatMap(List :: stream).collect(Collectors.toList());

        List<Integer> resultFlat = listOfLists.stream().flatMap(List::stream).collect(Collectors.toList());
        resultFlat.forEach(r -> System.out.print(">> "+r));

        //  Compute the product of a list of integers.
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        Optional<Integer> product = numbers.stream().reduce((a,b) -> a*b);
        int p12 = numbers.stream().reduce(2,(a,b) -> a*b);
        System.out.println(product);
        System.out.println(p12);
        int size = (int) numbers.stream().count();
        Optional<Integer> avg =          numbers.stream().reduce((a, b) -> a*b);

        List<String> resName = employees.stream().filter(e -> e.getSalary() > 75000).map(Employee:: getName).collect(Collectors.toList());
        resName.forEach(r -> System.out.println("--> "+r));

        List<Employee> sorted = employees.stream()
                .sorted(Comparator.comparing(Employee:: getName).reversed()
                        .thenComparing(Employee:: getSalary)
                        )
                .collect(Collectors.toList());
        System.out.println("sorted -"+sorted);

        List<Employee> sortedList = employees.stream().sorted(
                Comparator.comparing(Employee :: getName).reversed())
                        .collect(Collectors.toList());
        List<Employee> sorted2 = employees.stream().sorted((Comparator.comparing(Employee::getName).reversed())).collect(Collectors.toList());

        Map<Double,String> map = employees.stream().collect(Collectors
                .groupingBy
                        (Employee :: getSalary,
                                Collectors.mapping(Employee :: getName,Collectors.joining(" "))));

        System.out.println("------>> "+map);
        System.out.println(sorted);
        System.out.println(sorted2);

        List<String> numberStrings = Arrays.asList("1", "2", "3", "4", "5");
        List<Integer> integers1 = numberStrings.stream().map(Integer::parseInt).collect(Collectors.toList());
        List<String> strList = integers1.stream().map(String::valueOf).collect(Collectors.toList());

        //  Limit and Skip
        List<Integer> numbers2 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20);
        List<Integer> numbers3 = numbers2.stream().skip(5).limit(2).collect(Collectors.toList());
        System.out.println(numbers3);

        List<String> names = Arrays.asList("John", "Jane", "Jake");
        String conname = names.stream().collect(Collectors.joining("|","> ","."));
        System.out.println(conname);

        // Optional and Find Operations
        Optional<Employee> firstE = employees.stream().findFirst();
        System.out.println(firstE);
        Optional<String> firstEN = employees.stream().findFirst().map(Employee::getName);
        System.out.println(firstEN);

        boolean any = employees.stream().anyMatch(e -> e.getSalary() > 1);
        boolean all = employees.stream().allMatch(e -> e.getSalary() > 1);
        boolean none = employees.stream().noneMatch(e -> e.getSalary() > 1);
        System.out.println(any);
        System.out.println(all);
        System.out.println(none);

        //  Peeking into a Stream
        List<Integer> numbersP = Arrays.asList(1, 2, 3, 4, 5);
        numbersP.stream().peek(n -> System.out.println(n*5));
        // Counting with Filtering
        int count = (int) employees.stream().filter(e -> e.getSalary() > 0).count();
        System.out.println(count);

        ComputeMath computeMath = (a,b,c) -> {
            int d =0;
            d = a+b;
            d = d-c;
            return d;
        };

        System.out.println("compute math "+ computeMath.process(100,200,50));
    }

    public static void main(String[] args) {
        playFilter();
    }
}

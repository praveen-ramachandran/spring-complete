package com.play.core.immutable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;

public class ImmutableMain {
    public static void main(String[] args) {
        Employee e = new Employee("test",new Date(),1, new ArrayList<>(Arrays.asList("1","2")),
                new Address("prin","900"));
        System.out.println(e);
        e.getDoj().setDate(5);
        System.out.println(e);
        e.getAddress().setCity("jer");
        System.out.println(e.getAddress().getCity());
    }
}

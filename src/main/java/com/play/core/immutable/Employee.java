package com.play.core.immutable;

import java.util.*;
import java.util.stream.Collectors;

public final class Employee {

    private final String name;
    private final Date doj;//mutable

    private final Integer id;

    private final List<String> mobile;

    private final Address address;

    public Employee(String name, Date doj, Integer id, List<String> mobile, Address address) {
        this.name = name;
        this.doj = doj;
        this.id = id;
        this.mobile = mobile;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public Date getDoj() {
        return (Date) doj.clone();
    }

    public List<String> getMobile() {
        return new ArrayList<>(mobile);
    }

    public Address getAddress() {
        return new Address(address.getCity(),address.getZip());
    }

    public Integer getId() {
        return id;
    }
}

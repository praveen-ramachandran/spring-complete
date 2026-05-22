package com.play.core.equalshashcode;

import java.util.HashSet;
import java.util.Set;

public class CoreMain {
    public static void main(String[] args) {
        Review r1 = new Review(1,"Hi");
        Review r2 = new Review(1,"Hi");
        Set<Review> set = new HashSet<Review>();
        set.add(r1);
        set.add(r2);
        System.out.println(set);

        ReviewNoHashCode rnh1 = new ReviewNoHashCode(1,"Hi");
        ReviewNoHashCode rnh2 = new ReviewNoHashCode(1,"Hi");
        Set<ReviewNoHashCode> setnh = new HashSet<ReviewNoHashCode>();
        setnh.add(rnh1);
        setnh.add(rnh2);
        System.out.println(setnh);



    }
}

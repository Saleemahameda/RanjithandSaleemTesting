package com.iptclass;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamConcept {

    static void method1() {

        String[] heroArray = {"Vijay","Ajith","Kamal","Ajith","Vijay"};

        List<String> heroList = Arrays.stream(heroArray)
                .collect(Collectors.toList());

        System.out.println(heroList);
    }

    static void method2() {

        List<Integer> numberList = Arrays.asList(0,1,2,3,4,5,6,7,8,9);

//      for(int num:numberList) {
//          System.out.println(num);
//      }

        numberList.forEach(num -> System.out.println(num));

        List<Integer> evenNumber = numberList.stream()
                .filter(num -> num % 2 == 0)
                .collect(Collectors.toList());

        System.out.println(evenNumber);
    }

    public static void main(String[] args) {

        method2();
    }
}
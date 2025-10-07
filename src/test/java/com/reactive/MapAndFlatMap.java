package com.reactive;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@SpringBootTest
public class MapAndFlatMap {
    @Test
    void mapAndFlatMap() {

        List<String> names = Arrays.asList("Ajeet", "Data testing");

        List<String> nameList = names.stream().map(name -> name.toUpperCase()).collect(Collectors.toList());

        System.out.println(nameList);

        //FlatMap

        List<List<String>> namesList=Arrays.asList(Arrays.asList("Ajeet", "Data testing"), Arrays.asList("jai", "Ho"));

        List<String> stringList = namesList.stream().flatMap(namess -> namess.stream().map(name -> name.toUpperCase())).collect(Collectors.toList());
        System.out.println( stringList);

    }

}

package com.practice.practice;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Main {

	public static void main(String[] args) {

		List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 5, 6, 6, 7, 10);
		HashSet<Integer> hash = new HashSet<>();

		list.stream().filter(f -> !hash.add(f)).forEach(System.out::println);
		
		String str = "Hhello";
		
		Map<Character,Long> map = str.chars().mapToObj(f-> Character.toLowerCase((char)f))
		.collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()));
		
		List<Character> collect = map.entrySet().stream().filter(f->f.getValue()>1).map(f->f.getKey()).collect(Collectors.toList());
		
		System.out.println(collect);
		
		List<String> strList = List.of("Apple", "Deepanshu", "Rich", "America");
		
		Map<Integer, List<String>> leng = strList.stream().collect(Collectors.groupingBy(String::length));
		
		System.out.println(leng);
		
		

	}

}

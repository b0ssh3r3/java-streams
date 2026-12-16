package com.practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;


public class Main {

	public static void main(String[] args) {

		List<Employee> empList = new ArrayList<Employee>();
		empList.add(new Employee(101, "Deepanshu Kushwaha", "Java Fullstack", 900000.00));
		empList.add(new Employee(102, "Ankit Koshta", "SAP/Fullstack", 300000.00));
		empList.add(new Employee(103, "Chetan Dubey", "SAP", 550000.00));
		empList.add(new Employee(104, "Iteesh Dubey", "SAP", 220000.00));
		empList.add(new Employee(104, "Shubham Soni", "SAP/Fullstack", 200000.00));

		List<String> str = List.of("Hello", "Deepanshu", "Kushwaha", "Hello");

		// Find sum of string characters
		System.out.println("----------------Find sum of string characters-------------------");
		int count = str.stream().mapToInt(String::length).sum();
		System.out.println(count);

		// Concatenation string to each string on a list
		System.out.println("----------------Concatenation string to each string on a list-------------------");
		List<String> l = str.stream().map(f -> f.concat("123")).collect(Collectors.toList());
		System.out.println(l);

		// Find frequency of string in list
		System.out.println("----------------Find frequency of string in list-------------------");
		Map<String, Long> map = str.stream().collect(Collectors.groupingBy(f -> f, Collectors.counting()));
		for (Map.Entry<String, Long> s : map.entrySet()) {
			System.out.println(s.getKey() + " -> " + s.getValue());
		}

		// Print number greater than 10
		System.out.println("----------------Print number greater than 10-------------------");
		List<Integer> list1 = List.of(10, 20, 30, 4, 5, 6, 80);
		list1.stream().filter(f -> f > 10).forEach(System.out::println);

		// Square of number
		System.out.println("----------------Square of number-------------------");
		list1.stream().map(f -> f * f).forEach(System.out::println);

		List<List<Integer>> list2 = Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(4, 5, 6));

		// Flatten the nested object
		System.out.println("----------------Flatten the nested object-------------------");
		list2.stream().flatMap(f -> f.stream()).forEach(System.out::println);

		List<String> list3 = Arrays.asList("Hello world", "Java Stream");

		// Convert sentence into words
		System.out.println("----------------Convert sentence into words-------------------");
		list3.stream().flatMap(f -> Arrays.stream(f.split(" "))).forEach(System.out::println);

		List<String> l4 = List.of("Java", "Springboot", "Is", "Awesome");

		// Join / concatenate strings using ,
		System.out.println("----------------Join / concatenate strings using -------------------");
		String joinedString = l4.stream().collect(Collectors.joining(","));
		System.out.println(joinedString);

		List<String> list5 = Arrays.asList("A", "B", "A", "C", "B");

		// Grouped data based on key
		System.out.println("----------------Grouped data based on key-------------------");
		Map<String, List<String>> grouped = list5.stream().collect(Collectors.groupingBy(x -> x));
		for (Map.Entry<String, List<String>> f : grouped.entrySet()) {
			System.out.println("->>>>>>>" + f.getKey() + " " + f.getValue());
		}

		List<Integer> list6 = List.of(1, 2, 3, 4, 4, 5, 5, 6, 7, 8, 9, 10, 11, 12, 14, 15);

		// Partitioning (Even/Odd)
		System.out.println("----------------Partitioning (Even/Odd)-------------------");
		Map<Boolean, List<Integer>> partitionedList = list6.stream()
				.collect(Collectors.partitioningBy(x -> x % 2 == 0));

		for (Map.Entry<Boolean, List<Integer>> f : partitionedList.entrySet()) {
			System.out.println(f.getKey() + " " + f.getValue());
		}

		// Partitioning by string length
		System.out.println("----------------Partitioning by string length-------------------");
		List<String> list7 = List.of("Hello", "deepanshu", "you", " are ", "awesome", "deep");
		Map<Boolean, List<String>> partitionedList1 = list7.stream()
				.collect(Collectors.partitioningBy(x -> x.trim().length() > 4));

		for (Map.Entry<Boolean, List<String>> f : partitionedList1.entrySet()) {
			System.out.println(f.getKey() + " " + f.getValue());
		}

		// Max / Min using Collectors
		System.out.println("----------------Max / Min using Collectors-------------------");
		List<Integer> list8 = List.of(1, 2, 3, 4, 5, 7, 8, 9, 3, 10, 24, 25, 20);

		Optional<Integer> maxedInt = list8.stream().collect(Collectors.maxBy(Comparator.naturalOrder()));
		Optional<Integer> minInt = list8.stream().collect(Collectors.minBy(Comparator.naturalOrder()));

		System.out.println(maxedInt.get() + " " + minInt.get());

		// Summing values
		System.out.println("-----------------Summing values-------------------");
		int summedValue = list8.stream().collect(Collectors.summingInt(x -> x));
		System.out.println("sum -> " + summedValue);

		// Mapping inside grouping (ADVANCED)
		System.out.println("-----------------Mapping inside grouping (ADVANCED)-------------------");
		Map<String, List<String>> empMapping = empList.stream().collect(Collectors.groupingBy(
				Employee::getDepartmentName, Collectors.mapping(Employee::getEmpName, Collectors.toList())));

		for (Map.Entry<String, List<String>> f : empMapping.entrySet()) {
			System.out.println(f.getKey() + " -> " + f.getValue());
		}

		// reduce() example :: syntax :: list.stream().reduce(identity, (a, b) ->
		// result);
		System.out.println("-----------------reduce example-------------------");
		Integer listExp = list8.stream().reduce(0, (a, b) -> a + b);
		System.out.println(listExp);

		// find max from elements using reduce()
		System.out.println("-----------------find max from elements using reduce()-------------------");
		Integer listTest = list8.stream().reduce(Integer.MIN_VALUE, (a, b) -> a > b ? a : b);
		System.out.println(listTest);

		int product = list8.stream().reduce(1, (a, b) -> a * b);

		System.out.println(product);

		// find max from elements using max() and Comparator
		System.out.println("-----------------find max from elements using max() and Comparator-------------------");
		int max1 = list8.stream().max(Comparator.naturalOrder()).get();
		System.out.println(max1);

		int max2 = list8.stream().reduce(0, (a, b) -> a > b ? a : b);

		// sum of elements using mapInt()
		System.out.println("-----------------sum of elements using mapInt()-------------------");
		int sum1 = list8.stream().mapToInt(Integer::intValue).sum();
		System.out.println(sum1);

		List<Integer> list9 = List.of(6, 7, 8, 2, 3, 4, 4, 11, 23, 4, 56, 67);
		// sorting at natural order
		System.out.println("-----------------Natural order sorting below-------------------");
		list9.stream().sorted().forEach(System.out::println);

		// sorting at reverse order
		System.out.println("-----------------reverse order sorting below-------------------");
		list9.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);

		// sorting strings natural order
		System.out.println("-----------------sorting strings natural order-------------------");
		l4.stream().sorted().forEach(System.out::println);

		// sorting string reverse order
		System.out.println("-----------------sorting string reverse order-------------------");
		l4.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);

		// custom sorting on object
		System.out.println("-----------------custom sorting on object-------------------");
		empList.stream().sorted(Comparator.comparing(Employee::getEmpName))
				.forEach(f -> System.out.println(f.getEmpName()));

		// custom reverse sorting on object
		System.out.println("-----------------custom reverse sorting on object-------------------");
		empList.stream().sorted(Comparator.comparing(Employee::getEmpName).reversed())
				.forEach(f -> System.out.println(f.getEmpName()));

		// custom sorting on multiple fields on object
		System.out.println("-----------------custom sorting on multiple fields on object-------------------");
		empList.stream().sorted(Comparator.comparing(Employee::getEmpName).thenComparing(Employee::getSalary))
				.forEach(f -> System.out.println(f.getEmpName()));

		// find second highest element from the list
		System.out.println("-----------------find second highest element from the list---------------------");
		int secondHighestInt = list8.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(-1); // return -1 instead of not found
		System.out.println(secondHighestInt);

		// Optional + findFirst() + findAny()
		System.out.println("--------------------Optional + findFirst() + findAny()-------------------------");		
		Optional<String> op1 = Optional.ofNullable(null);
		System.out.println(op1.orElse("op1 is null"));
//		op1.orElseThrow(() -> "test");
//		op1.orElseGet(() -> "test");
//		op1.orElseThrow(() -> new RuntimeException("op1 is null"));
		                                                                                                                                                                                    
		// Count Occurrence of Each Character
		System.out.println("--------------------Count Occurrence of Each Character----------------------------------");
		String hello = "Hello";
		
		Map<Character,Long> charOccurance= hello.chars().mapToObj(c -> (char)c).collect(Collectors.groupingBy(f-> f, Collectors.counting()));
		for(Map.Entry<Character,Long> m1 : charOccurance.entrySet()) {
			System.out.println(m1.getKey() +" <--> "+m1.getValue());
		}
		
	}
}
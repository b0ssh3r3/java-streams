package com.streams.easy;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Main {

	public static void main(String[] args) {

		// Q1 :: Find all distinct elements from a list
		List<Integer> listOf1 = List.of(1,2,3,3,4,4,5,6,7,8);
		List<Integer> distinctList = listOf1.stream().distinct().collect(Collectors.toList());
		
		// Q2 :: Find the average of all numbers in a list
		List<Integer> listOf2 = List.of(1,2,3,3,4,4,5,6,7,8);
		double avgOfList = listOf2.stream().mapToInt(Integer::intValue).average().orElse(0.0);
		
		// Q3 :: Sort a list of integers in ascending & descending order using streams
		List<Integer> listOf3 = List.of(1,2,3,3,4,4,5,6,7,8);
		List<Integer> ascList = listOf3.stream().sorted(Comparator.naturalOrder()).toList();
		List<Integer> descList = listOf3.stream().sorted(Comparator.reverseOrder()).toList();
		
		// Q4 :: Count how many string start with a specific letter (like "A")
		List<String> strList = List.of("Apple","Deepanshu","Rich","America");
		long countA = strList.stream().filter(f->f.startsWith("A")).count();
		
		// Q5 :: Join all strings in a list into single comma separated string
		List<String> strList1 = List.of("Apple","Deepanshu","Rich","America");
		String joinendStr = strList1.stream().collect(Collectors.joining(","));
		
		// Q6 :: Check if all elements are positive numbers
		List<Integer> listOf4 = List.of(1,-2,3,3,4,4,5,6,-7,8);
		long checkAllPositive = listOf4.stream().filter(f->f < 0).count();

		// Q7 :: Check if any number is divisible by 3
		List<Integer> listOf5 = List.of(1,2,3,3,4,4,5,6,7,8);
		boolean anyDivisibleBy3 = listOf5.stream().anyMatch(f->f%3==0);
		
		// Q8 :: Flatten the list of list
		List<List<Integer>> listOf6 = List.of(List.of(1,2,3,3,4,4,5,6,7,8),List.of(1,2,3,3,4,4,5,6,7,8),List.of(1,2,3,3,4,4,5,6,7,8));
		List<Integer> flattenList = listOf6.stream().flatMap(f->f.stream()).collect(Collectors.toList());
		List<Integer> flattenList1 = listOf6.stream().flatMap(List::stream).collect(Collectors.toList());

		// Q9 :: Find the first non-empty string in a list.
		List<String> strList2 = List.of("","Apple","Deepanshu","Rich","America");
		String firstNonEmpty = strList2.stream().filter(f->!f.isEmpty()).findFirst().orElse("");
		
		// Q10 :: Find he second highest number in a list using streams.
		List<Integer> listOf7 = List.of(1,2,3,3,4,4,5,6,7,8);
		Integer secondHighestNum = listOf7.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(0);
		System.out.println(secondHighestNum);
		
		
		
	}

}

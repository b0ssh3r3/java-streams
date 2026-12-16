package com.streams.supereasy;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {

	public static void main(String[] args) {

		// Q1 :: Different way to create stream
		// 1.
		List<String> name = Arrays.asList("deep", "kush");
		
		// 2.
		String[] arr = {"java", "my","love"};
		Stream<String> arrStream = Arrays.stream(arr);
		
		// 3.
		Stream<Integer> streamOfInt = Stream.of(1,2,3,4,5);
		
		// 4.
		Stream<Double> genStream = Stream.generate(Math::random).limit(5);
		
		// Q2 :: Filter even number from a list
		List<Integer> listOf = List.of(1,2,3,4,5,6,7,8);
		List<Integer> evenNums = listOf.stream().filter(f->f%2==0).collect(Collectors.toList());
		
		// Q3 :: Convert numbers in the list of their squares
		List<Integer> listOf1 = List.of(1,2,3,4,5,6,7,8);
		List<Integer> squareList = listOf.stream().map(f->f*f).collect(Collectors.toList());

		// Q4 :: Square even number from list
		List<Integer> listOf2 = List.of(1,2,3,4,5,6,7,8);
		List<Integer> evenNumSquares = listOf2.stream().filter(f->f%2==0).map(f->f*f).collect(Collectors.toList());
		
		// Q5 :: Find the first greater number than 10 from list
		List<Integer> listOf3 = List.of(1,2,3,4,5,6,7,8,9,10,11,12);
		Integer firstGreaterThan10 = listOf3.stream().filter(f-> f>10).findFirst().get();
		
		// Q6 :: Count how many number are greater than 5 in List
		List<Integer> listOf4 = List.of(1,2,3,4,5,6,7,8,9,10,11,12);
		long countGreaterThan5 = listOf4.stream().filter(f->f>5).count();
		
		// Q7 :: Find the sum/product of all numbers in list
		List<Integer> listOf5 = List.of(1,2,3,4,5,6,7,8,9,10,11,12);
		Integer sumOflist = listOf5.stream().reduce(0,(a,b)->a+b);
		Integer prodOflist = listOf5.stream().reduce(1,(a,b)->a*b);
		
		// Q8 :: Find sum of even numbers in list
		List<Integer> listOf6 = List.of(1,2,3,4,5,6,7,8,9,10,11,12);
		Integer evenNumSum = listOf6.stream().filter(f->f%2==0).reduce(0,(a,b)->a+b);
		
		// Q9 :: Find the maximum number in list
		List<Integer> listOf7 = List.of(1,2,3,4,5,6,7,8,9,10,11,12);
		Integer maxbycomparater = listOf7.stream().sorted(Comparator.reverseOrder()).findFirst().get();
		// or
		Integer maxbyreduce = listOf7.stream().reduce(0,(a,b)->Integer.max(a, b));
		// or
		Integer maxbyreduce1 = listOf7.stream().reduce(Integer::max).get();
		
		// Q10 :: Sum of squares of even numbers in list
		List<Integer> listOf8 = List.of(1,2,3,4,5,6,7,8,9,10,11,12);
		Integer sumOfSquarsOfList = listOf8.stream().map(f->f*f).reduce(0,(a,b)->a+b);
		
	}

}

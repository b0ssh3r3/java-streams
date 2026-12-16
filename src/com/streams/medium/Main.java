package com.streams.medium;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Main {

	public static void main(String[] args) {

		Employee emp1 = new Employee(101, "Deepanshu", 26, 2500000D, "IT");
		Employee emp2 = new Employee(102, "Ankit", 27, 250000D, "SAP");
		Employee emp3 = new Employee(104, "Shubham", 28, 1800000D, "SAP");
		Employee emp4 = new Employee(105, "Kishan", 28, 2200000D, "IT");
		Employee emp5 = new Employee(106, "Ashu", 26, 1700000D, "IT");
		Employee emp6 = new Employee(69, "Savyasachi", 27, 2000000D, "IT");
		List<Employee> empList = new ArrayList<Employee>();
		empList.add(emp1);
		empList.add(emp2);
		empList.add(emp3);
		empList.add(emp4);
		empList.add(emp5);
		empList.add(emp6);

		// Q1. Sort list of employee by salary
		List<Employee> sortedBySalary = empList.stream().sorted(Comparator.comparing(Employee::getEmpSalary))
				.collect(Collectors.toList());

		// Q2. Calculate average age of a list of person objects using java streams
		double avgSalary = empList.stream().map(Employee::getEmpSalary).mapToDouble(Double::doubleValue).average()
				.orElse(0.0);

		// Q3. Partition number in even and odd list
		List<Integer> listOf1 = List.of(1, 2, 3, 3, 4, 4, 5, 6, 7, 8);
		Map<Boolean, List<Integer>> evenOrOdd = listOf1.stream().collect(Collectors.partitioningBy(f -> f % 2 == 0));
		for (Map.Entry<Boolean, List<Integer>> m : evenOrOdd.entrySet()) {
			System.out.println(m.getKey() + " -> " + m.getValue());
		}

		// Q4. Group list of words by their length using streams
		List<String> strList = List.of("Apple", "Deepanshu", "Rich", "America");
		Map<Integer, List<String>> groupByLength = strList.stream().collect(Collectors.groupingBy(String::length));
		for (Map.Entry<Integer, List<String>> m : groupByLength.entrySet()) {
			System.out.println(m.getKey() + " -> " + m.getValue());
		}

		// Q5. Count occurrence of each element
		List<Integer> listOf2 = List.of(1, 2, 3, 3, 4, 4, 5, 6, 7, 8);
		Map<Integer, Long> occreneceOfEachWord = listOf2.stream()
				.collect(Collectors.groupingBy(f -> f, Collectors.counting()));

		// or
		String hello = "Hello";
		Map<Character, Long> occreneceOfEachLetter = hello.chars().mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(f -> f, Collectors.counting()));

		// Q6. Group employees by department and calculate average salary
		Map<String, Double> avgSalaryDepartment = empList.stream().collect(
				Collectors.groupingBy(Employee::getEmpDepartment, Collectors.averagingDouble(Employee::getEmpSalary)));

		// Q7. Find the highest paid employee in each department

		Map<String, Optional<Employee>> highestPaidSalaryPerDepartment = empList.stream().collect(Collectors.groupingBy(
				Employee::getEmpDepartment, Collectors.maxBy(Comparator.comparing(Employee::getEmpSalary))));

		// Q8. Find all department with more than 2 employees
		List<Entry<String, Long>> departmenHaveMoreThan2Emp = empList.stream()
				.collect(Collectors.groupingBy(Employee::getEmpDepartment, Collectors.counting())).entrySet().stream()
				.filter(f -> f.getValue() > 2).toList();

		// Q9. Find department with the highest average salary
		Entry<String, Double> highestAvgSalaryPerDepartment = empList.stream()
				.collect(Collectors.groupingBy(Employee::getEmpDepartment,
						Collectors.averagingDouble(Employee::getEmpSalary)))
				.entrySet().stream().max(Map.Entry.comparingByValue()).orElseThrow();

		// Q10. Find most frequent character in string
		String str = "HhelloDeep";
		Optional<Entry<Character, Long>> mostFrequentCharacter = str.chars().mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream()
				.max(Map.Entry.comparingByValue());

		// Q11. Find the first non repeating character in string
		Character firstNonRepeatingCharacter = str.chars().mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(f -> f, LinkedHashMap::new, Collectors.counting())).entrySet().stream()
				.filter(f -> f.getValue() == 1).map(f -> f.getKey()).findFirst().orElse(' ');

	}

}

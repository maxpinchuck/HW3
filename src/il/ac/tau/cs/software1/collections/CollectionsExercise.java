package il.ac.tau.cs.software1.collections;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Collections;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * 
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Integer> resultMap = new HashMap<Character, Integer>();
		Map<Character, Map<String, Integer>> countingMap = new HashMap<Character, Map<String, Integer>>();
		for (Map<Character, Set<String>> map : mapsList)
			for (Character key : map.keySet())
				if (!countingMap.containsKey(key)) {
					countingMap.put(key, new HashMap<String, Integer>());
				}
		for (Map<Character, Set<String>> map : mapsList)
			for (Character key : map.keySet())
				for (String value : map.get(key)) {
					Map<String, Integer> innerMap = countingMap.get(key);
					if (innerMap.containsKey(value)) {
						int count = innerMap.get(value);
						innerMap.put(value, count + 1);
					} else
						innerMap.put(value, 1);
				}
		for (Character key : countingMap.keySet()) {
			int maxCount = 0;
			Map<String, Integer> innerMap = countingMap.get(key);
			for (String value : innerMap.keySet())
				if (innerMap.get(value) > maxCount)
					maxCount = innerMap.get(value);
			resultMap.put(key, maxCount);
		}
		return resultMap;
	}

	/*
	 * @pre: p is a prime number
	 * 
	 * @pre: the numbers in lst are not negative
	 * 
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> resultList = new ArrayList<Integer>(lst);
		Collections.sort(resultList, (a, b) -> {
			double cosA = Math.cos(a % p);
			double cosB = Math.cos(b % p);
			return Double.compare(cosA, cosB);
		});
		return resultList;
	}
}

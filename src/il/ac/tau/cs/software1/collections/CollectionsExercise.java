package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Integer> result = new HashMap<>();

		Map<Character, Map<String, Integer>> tempMap = new HashMap<>();
		for (Map<Character, Set<String>> map : mapsList) {
			for (Map.Entry<Character, Set<String>> entry : map.entrySet()) {
				Character key = entry.getKey();
				if (!tempMap.containsKey(key)) {
					tempMap.put(key, new HashMap<>());
				}

				Set<String> valueSet = entry.getValue();
				Map<String, Integer> innerMap = tempMap.get(key);
				if (valueSet != null) {
					for (String value : valueSet) {
					innerMap.put(value, innerMap.getOrDefault(value, 0) + 1);
					}
				}
			}
		}

		for (Map.Entry<Character, Map<String, Integer>> entry : tempMap.entrySet()) {
			Character key = entry.getKey();
			Map<String, Integer> innerMap = entry.getValue();
			int maxCount = 0;
			for (Integer valueCount : innerMap.values()) {
				if (valueCount > maxCount) {
					maxCount = valueCount;
				}
			}
			result.put(key, maxCount);
		}

		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		ArrayList<Integer> copy = new ArrayList<>(lst);
		Collections.sort(copy, (a, b) -> {
			double cosA = Math.cos(a % p);
			double cosB = Math.cos(b % p);
			return Double.compare(cosA, cosB);
		});
		return copy;
	}
}

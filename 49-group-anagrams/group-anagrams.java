import java.util.*;

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String, List<String>> map = new HashMap<>();

        for (int i = 0; i < strs.length; i++) {

            // Step 1: Convert word into character array
            char[] arr = strs[i].toCharArray();

            // Step 2: Sort the characters
            Arrays.sort(arr);

            // Step 3: Convert sorted array into String
            String key = new String(arr);

            // Step 4: Check whether key already exists
            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }

            // Step 5: Add original word to its group
            map.get(key).add(strs[i]);
        }

        // Step 6: Return all groups
        return new ArrayList<>(map.values());
    }
}
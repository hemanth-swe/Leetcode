import java.util.*;

class Solution {
    public int countSubarrays(int[] nums) {
        Map<Integer, Integer> freq = new HashMap<>();
        int valid = 0;

        for (int num : nums) {
            int count = freq.getOrDefault(num, 0);
            if (count > 0) {
                valid++;
            }
            freq.put(num, count + 1);
        }

        return valid;
    }
}
import java.util.Arrays;

class Solution {
    public int lengthOfLongestSubstring(String s) {

        int[] lastSeen = new int[128];
        Arrays.fill(lastSeen, -1);

        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);

            // Check for a duplicate inside the current window
            if (lastSeen[ch] >= left) {
                left = lastSeen[ch] + 1;
            }

            // Store the current character's index
            lastSeen[ch] = right;

            // Update maximum substring length
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}
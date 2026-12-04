
class Solution {
    public String minWindow(String s, String t) {

        if (s.length() < t.length()) {
            return "";
        }

        int[] required = new int[128];
        int[] window = new int[128];

        // 1. Count required character frequencies
        for (int i = 0; i < t.length(); i++) {
            required[t.charAt(i)]++;
        }

        // 2. Count distinct required characters
        int requiredUnique = 0;

        for (int i = 0; i < 128; i++) {
            if (required[i] > 0) {
                requiredUnique++;
            }
        }

        int have = 0;
        int left = 0;

        int minLength = Integer.MAX_VALUE;
        int minStart = 0;

        // 3. Expand the window
        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);
            window[ch]++;

            // Check whether requirement is satisfied
            if (required[ch] > 0 &&
                window[ch] == required[ch]) {
                have++;
            }

            // 4. Shrink while window is valid
            while (have == requiredUnique) {

                int currentLength = right - left + 1;

                // Update minimum window
                if (currentLength < minLength) {
                    minLength = currentLength;
                    minStart = left;
                }

                char leftChar = s.charAt(left);

                // Check whether removing this character
                // will make the window invalid
                if (required[leftChar] > 0 &&
                    window[leftChar] == required[leftChar]) {
                    have--;
                }

                window[leftChar]--;
                left++;
            }
        }

        // 5. Return answer
        if (minLength == Integer.MAX_VALUE) {
            return "";
        }

        return s.substring(minStart, minStart + minLength);
    }
}



class Solution {
    public boolean checkInclusion(String s1, String s2) {

        if (s1.length() > s2.length()) {
            return false;
        }

        int[] s1count = new int[26];
        int[] windowcount = new int[26];

        // Step 1: Count characters in s1
        for (int i = 0; i < s1.length(); i++) {
            s1count[s1.charAt(i) - 'a']++;
        }

        // Step 2: Count characters in first window
        for (int i = 0; i < s1.length(); i++) {
            windowcount[s2.charAt(i) - 'a']++;
        }

        // Step 3: Compare first window
        if (Arrays.equals(s1count, windowcount)) {
            return true;
        }

        // Step 4: Slide the window
        for (int i = s1.length(); i < s2.length(); i++) {

            // Remove outgoing character
            char outgoing = s2.charAt(i - s1.length());
            windowcount[outgoing - 'a']--;

            // Add incoming character
            char incoming = s2.charAt(i);
            windowcount[incoming - 'a']++;

            // Compare frequencies
            if (Arrays.equals(s1count, windowcount)) {
                return true;
            }
        }

        return false;
    }
}

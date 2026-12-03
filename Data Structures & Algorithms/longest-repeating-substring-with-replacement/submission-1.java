class Solution {
    public int characterReplacement(String s, int k) {
        int[] count=new int[26];
        int i=0;
        int maxfreq=0;
        int max=0;

        for(int j=0;j<s.length();j++){
            char current=s.charAt(j);
            count[current-'A']++;
            maxfreq=Math.max(maxfreq,count[current-'A']);
            while((j-i+1)-maxfreq>k){
                count[s.charAt(i)-'A']--;
                i++;
            }
            max=Math.max(max,j-i+1);
        }
        return max;
    }
}

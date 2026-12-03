class Solution {
    public int lengthOfLongestSubstring(String s) {
       
       Set<Character> ch=new HashSet<>();
       int i=0;
       int max=0;
       for(int j=0;j<s.length();j++){
        char curent=s.charAt(j);
        while(ch.contains(curent)){
            ch.remove(s.charAt(i));
            i++;
        }
        ch.add(curent);
        max=Math.max(max,j-i+1);
       }
       return max;
    }
}

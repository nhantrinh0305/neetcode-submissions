class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()){
        return false;
       }

       int[] count = new int[26];
       for (int i = 0; i < s.length(); i++){
        int index = s.charAt(i) - 'a';
        count[index] =  count[index] + 1;
       }

       for (int i = 0; i < t.length(); i++){
        int index = t.charAt(i) - 'a';
        count[index] =  count[index] - 1;
       }

       return Arrays.equals(count, new int[26]);
    }
}

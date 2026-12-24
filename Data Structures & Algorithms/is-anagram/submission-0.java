class Solution {
    public boolean isAnagram(String s, String t) {
        StringBuilder sb1 = new StringBuilder(s); 
        StringBuilder sb2 = new StringBuilder(t);

        if (sb1.length() != sb2.length()){
            return false;
        }
        
        for (int i = 0; i < sb1.length(); i++){
            for (int j = 0; j < sb2.length(); j++){
                if (sb1.charAt(i) == sb2.charAt(j)){
                    sb1.deleteCharAt(i);
                    sb2.deleteCharAt(j);
                    i--;
                    break;
                }
            }
        }
        return sb1.isEmpty() && sb2.isEmpty();
    }
}

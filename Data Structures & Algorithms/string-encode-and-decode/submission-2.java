class Solution {
    private static final char DELIMITER = '\u0100';

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String s : strs) {
            sb.append(s);
            sb.append(DELIMITER);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        StringBuilder temp = new StringBuilder();
        for (char c : str.toCharArray()) {
            if (c == DELIMITER) {
                result.add(temp.toString());
                temp.setLength(0);
            } else {
                temp.append(c);
            }
        }
        return result;
    }
}
class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb1 = new StringBuilder();

        for (String str : strs) {
            sb1.append(str.length());
            sb1.append('#');
            sb1.append(str);
        }

        return sb1.toString();
    }
   // 
    public List<String> decode(String str) {
        StringBuilder sb2 = new StringBuilder(str);
        List<String> result = new ArrayList<>();

        for (int i = 0; i < sb2.length(); i++) {
            int num = 0;

            while (sb2.charAt(i) != '#') {
                num = num * 10 + (sb2.charAt(i) - '0');
                i++;
            }

            StringBuilder temp = new StringBuilder();
            int k = i + 1;

            for (int j = 0; j < num; j++) {
                temp.append(sb2.charAt(k));
                k++;
            }

            result.add(temp.toString());
            i = k - 1;
        }

        return result;
    }
}
class Solution {
    public String reverseWords(String s) {
        String str = s.strip();
        List<String> string = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ' ') {
                if (sb.length() > 0) {
                    string.add(sb.toString());
                    sb.setLength(0);
                }
            } else {
                sb.append(str.charAt(i));
            }
        }   
        if (sb.length() > 0) {
            string.add(sb.toString());
        }
        int first = 0, last = string.size() - 1;
        while (first < last) {
            String temp = string.get(first);
            string.set(first, string.get(last));
            string.set(last, temp);
            first++;
            last--;
        }   
        return String.join(" ", string);
    }
}
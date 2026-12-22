class Solution {

    public String encode(List<String> strs) {
        StringBuilder st = new StringBuilder();
        for (int i = 0; i < strs.size(); i++) {
            String s = strs.get(i);
            st.append(s.length()).append('#').append(s);
        }
        return st.toString();
    }

   public List<String> decode(String str) {
    List<String> li = new ArrayList<>();
    int i = 0;
    while (i < str.length()) {
        int j = i;
        while (j < str.length() && str.charAt(j) != '#') {
            j++;
        }
        int len = Integer.parseInt(str.substring(i, j));
        i = j + 1;
        li.add(str.substring(i, i + len));
        i += len;
    }
    return li;
}
}
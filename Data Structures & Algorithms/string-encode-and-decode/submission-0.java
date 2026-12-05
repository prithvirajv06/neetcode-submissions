class Solution {

 public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String s : strs) {
            sb.append(s.length()).append('#').append(s);
        }
        return sb.toString();
    }

    public List<String> decode(String encoded_string) {
        List<String> result = new ArrayList<>();
        int i = 0;
        while (i < encoded_string.length()) {
            // Find the delimiter that ends the length prefix.
            int hash = encoded_string.indexOf('#', i);
            int len = Integer.parseInt(encoded_string.substring(i, hash));
            int start = hash + 1;
            result.add(encoded_string.substring(start, start + len));
            i = start + len;
        }
        return result;
    }
}

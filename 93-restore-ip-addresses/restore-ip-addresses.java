import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> result = new ArrayList<>();
        
        if (s == null || s.length() < 4 || s.length() > 12) {
            return result;
        }
        
        backtrack(s, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(String s, int index, List<String> parts, List<String> result) {
        
        if (parts.size() == 4) {
            if (index == s.length()) {
                result.add(String.join(".", parts));
            }
            return;
        }

    
        for (int len = 1; len <= 3; len++) {
            if (index + len > s.length()) {
                break;
            }

            String segment = s.substring(index, index + len);

        
            if (segment.length() > 1 && segment.startsWith("0")) {
                break;
            }

            
            int val = Integer.parseInt(segment);
            if (val > 255) {
                break;
            }

            parts.add(segment);
            backtrack(s, index + len, parts, result);
            parts.remove(parts.size() - 1); 
        }
    }
}

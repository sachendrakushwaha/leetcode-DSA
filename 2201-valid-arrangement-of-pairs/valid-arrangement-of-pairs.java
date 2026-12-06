import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> outDeg = new HashMap<>();
        Map<Integer, Integer> inDeg = new HashMap<>();

        for (int[] pair : pairs) {
            int u = pair[0], v = pair[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).addLast(v);
            outDeg.put(u, outDeg.getOrDefault(u, 0) + 1);
            inDeg.put(v, inDeg.getOrDefault(v, 0) + 1);
        }

    
        int start = pairs[0][0];
        for (int u : outDeg.keySet()) {
            if (outDeg.get(u) - inDeg.getOrDefault(u, 0) == 1) {
                start = u;
                break;
            }
        }

        
        Deque<Integer> stack = new ArrayDeque<>();
        List<int[]> route = new ArrayList<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            int curr = stack.peek();
            Deque<Integer> neighbors = adj.get(curr);
            if (neighbors != null && !neighbors.isEmpty()) {
                stack.push(neighbors.pollLast());
            } else {
                stack.pop();
                if (!stack.isEmpty()) {
                    route.add(new int[]{stack.peek(), curr});
                }
            }
        }

        Collections.reverse(route);
        return route.toArray(new int[pairs.length][2]);
    }
}
import java.util.*;

class Solution {
    public String removeDuplicateLetters(String s) {
        Map<Character, Integer> h = new HashMap<>();
        char[] a = s.toCharArray();

        for (char x : a) {
            h.put(x, h.getOrDefault(x, 0) + 1);
        }

        Set<Character> visited = new HashSet<>();
        Deque<Character> stack = new ArrayDeque<>();

        for (char x : a) {
            h.put(x, h.get(x) - 1);

            if (visited.contains(x)) {
                continue;
            }

            while (!stack.isEmpty() && stack.peek() > x && h.get(stack.peek()) > 0) {
                visited.remove(stack.pop());
            }

            stack.push(x);
            visited.add(x);
        }

        StringBuilder res = new StringBuilder();
        while (!stack.isEmpty()) {
            res.append(stack.removeLast());
        }

        return res.toString();
    }
}
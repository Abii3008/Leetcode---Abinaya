// Last updated: 19/12/2026, 22:14:25
class Solution {
    public String countOfAtoms(String formula) {
        Stack<Map<String, Integer>> stack = new Stack<>();
        stack.push(new HashMap<>());
        int i = 0;
        while (i < formula.length()) {
            char ch = formula.charAt(i);
            if (ch == '(') {
                stack.push(new HashMap<>());
                i++;
            } 
            else if (ch == ')') {
                Map<String, Integer> current = stack.pop();
                i++;
                int num = 0;
                while (i < formula.length() && Character.isDigit(formula.charAt(i))) {
                    num = num * 10 + (formula.charAt(i) - '0');
                    i++;
                }
                if (num == 0) num = 1;
                for (String atom : current.keySet()) {
                    int count = current.get(atom) * num;
                    stack.peek().put(atom,
                        stack.peek().getOrDefault(atom, 0) + count);
                }
            } 
            else {
                StringBuilder atom = new StringBuilder();
                atom.append(ch);
                i++;
                while (i < formula.length() &&
                       Character.isLowerCase(formula.charAt(i))) {
                    atom.append(formula.charAt(i));
                    i++;
                }
                int num = 0;
                while (i < formula.length() &&
                       Character.isDigit(formula.charAt(i))) {
                    num = num * 10 + (formula.charAt(i) - '0');
                    i++;
                }
                if (num == 0) num = 1;
                String name = atom.toString();
                stack.peek().put(name,
                    stack.peek().getOrDefault(name, 0) + num);
            }
        }
        Map<String, Integer> result = stack.peek();
        List<String> atoms = new ArrayList<>(result.keySet());
        Collections.sort(atoms);
        StringBuilder ans = new StringBuilder();
        for (String atom : atoms) {
            ans.append(atom);
            int count = result.get(atom);
            if (count > 1) {
                ans.append(count);
            }
        }
        return ans.toString();
    }
}
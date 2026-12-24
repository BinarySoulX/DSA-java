class Solution { //Pattern: String+Stack(type: Operator Stack)
    public String decodeString(String s) {

        Stack<String> stack = new Stack<>();

        for (char c : s.toCharArray()) {
            if (c != ']') {
                stack.push(String.valueOf(c));
            } else {
                StringBuilder curr = new StringBuilder();
                while (!stack.isEmpty() && !stack.peek().equals("[")) {
                    curr.insert(0, stack.pop()); // keeps multi-char chunks in order
                }
                stack.pop(); // remove "["

                StringBuilder num = new StringBuilder();
                while (!stack.isEmpty() && Character.isDigit(stack.peek().charAt(0))) {
                    num.insert(0, stack.pop());
                }

                int count = Integer.parseInt(num.toString());
                stack.push(curr.toString().repeat(count));
            }
        }

        return String.join("", stack);
    }
}

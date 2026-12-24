class Solution { //type: operator Stack
    public String simplifyPath(String path) {
        Stack<String> stack = new Stack<>();

        for (String dir : path.split("/")) {
            if (dir.equals("..")) {
                if (!stack.isEmpty()) {
                    stack.pop();
                }
            } 
            else if(!dir.isEmpty() && !dir.equals(".")){
                stack.push(dir);
            }
        }
        return "/" + String.join("/", stack);  //builds from top to bottom
    }
}
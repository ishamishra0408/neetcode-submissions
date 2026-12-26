class Solution {
    public String simplifyPath(String path) {
        Stack<String> stack = new Stack<>();
        String[] paths= path.split("/");
        for(String p: paths){
            if(p.equals("..")){
                if(!stack.isEmpty()){
                    stack.pop();
                }
            }
            else if(!p.equals("") && !p.equals(".")){
                stack.push(p);
            }
        }
        return "/"+ String.join("/", stack);
    }
}
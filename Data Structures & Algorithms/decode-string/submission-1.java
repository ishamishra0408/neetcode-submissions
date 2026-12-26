class Solution {
    public String decodeString(String s) {
       Stack<String> strStack = new Stack<>();
       Stack<Integer> countStack = new Stack<>();
       StringBuilder curr = new StringBuilder();
       int k=0;
       for(char ch: s.toCharArray()){
        if(Character.isDigit(ch)){
            k=k*10+(ch-'0');
        }
        else if(ch=='['){
            strStack.push(curr.toString());
            countStack.push(k);
            curr= new StringBuilder();
            k=0;
        }
        else if(ch==']'){
            String temp = curr.toString();
            curr = new StringBuilder(strStack.pop());
            int count = countStack.pop();
            for(int i=0;i<count;i++){
                curr.append(temp);
            }
        }
        else{
            curr.append(ch);
        }
       }
        return curr.toString();
    }
}
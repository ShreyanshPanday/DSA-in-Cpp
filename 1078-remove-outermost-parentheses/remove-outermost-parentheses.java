class Solution {
    public String removeOuterParentheses(String s) {
        StringBuilder result = new StringBuilder("");
        int depth = 0;
        for(char parenthesis : s.toCharArray()){
            if(parenthesis == '('){
                if(depth > 0) result.append(parenthesis);
                depth++;
            } else{
                depth--;
                if(depth > 0) result.append(parenthesis);
            }
        }
        return result.toString();
    }
}
class Solution {
    public int maxDepth(String s) {
        int maxDepth = 0, depth = 0;
        for(char parenthesis : s.toCharArray()){
            if(parenthesis == '('){
                depth++;
                maxDepth = Math.max(maxDepth, depth);
            }else {
                if(parenthesis == ')') depth--;
            }
        }
        return maxDepth;
    }
}
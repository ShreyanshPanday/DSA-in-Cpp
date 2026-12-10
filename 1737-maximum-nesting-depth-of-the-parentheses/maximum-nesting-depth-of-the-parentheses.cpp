class Solution {
public:
    int maxDepth(string s) {
        int depth = 0, maxDepth = 0;
        for(auto parenthesis : s){
            if(parenthesis == '('){
                depth++;
                maxDepth = max(maxDepth, depth);
            }
            else if(parenthesis == ')') depth --;
        }
        return maxDepth;
    }
};
class Solution {
public:
    string removeOuterParentheses(string s) {
        string result;
        int depth = 0;
        for(auto parenthesis : s){
            if(parenthesis == '('){
                if(depth > 0) result += parenthesis;
                depth++;
            } else{
                depth--;
                if(depth > 0) result += parenthesis;
            }
        }
        return result;
    }
};
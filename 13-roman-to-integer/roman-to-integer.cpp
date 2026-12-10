class Solution {
private:
    static int romanValues(char value) {
        switch (value) {
        case 'I':
            return 1;
        case 'V':
            return 5;
        case 'X':
            return 10;
        case 'L':
            return 50;
        case 'C':
            return 100;
        case 'D':
            return 500;
        case 'M':
            return 1000;
        default:
            return 0;
        }
    }

public:
    int romanToInt(string s) {
        int integerValue = 0;
        for(int i = 0; i < s.size(); i++){
            int currentValue = romanValues(s[i]);
            if(i + 1 < s.size() && currentValue < romanValues(s[i + 1])) integerValue -= currentValue;
            else integerValue += currentValue;
        }
        return integerValue;
    }
};
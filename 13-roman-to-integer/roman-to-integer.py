class Solution:
    
    def romanToInt(self, s: str) -> int:
        romanValues = {'I': 1, 'V': 5, 'X': 10, 'L': 50, 'C': 100, 'D': 500, 'M': 1000}
        integerValue = 0
        for i in range(len(s)):
            currentValue = romanValues[s[i]]
            if i + 1 < len(s) and currentValue < romanValues[s[i + 1]]:
                integerValue -= currentValue
            else:
                integerValue += currentValue
        return integerValue
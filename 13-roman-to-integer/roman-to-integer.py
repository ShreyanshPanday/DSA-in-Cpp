class Solution:
    
    def romanToInt(self, s: str) -> int:
        def romanValues(value: str) -> int:
            match value:
                case 'I': return 1
                case 'V': return 5
                case 'X': return 10
                case 'L': return 50
                case 'C': return 100
                case 'D': return 500
                case 'M': return 1000
                case _:  return 0
        integerValue = 0
        for i in range(len(s)):
            currentValue = romanValues(s[i])
            if i + 1 < len(s) and currentValue < romanValues(s[i + 1]):
                integerValue -= currentValue
            else:
                integerValue += currentValue
        return integerValue
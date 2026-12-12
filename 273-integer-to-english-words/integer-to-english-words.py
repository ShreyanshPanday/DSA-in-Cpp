class Solution:
    below20 = ["", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"]

    tens = ["", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"]
    
    thousands = ["", "Thousand", "Million", "Billion"]
    
    def helper(self, num: int) -> str:
        if num == 0:
            return ""
        if num < 20:
            return self.below20[num]
        if num < 100:
            rem = self.helper(num % 10)
            return self.tens[num // 10] + (" " + rem if rem else "")
        rem = self.helper(num % 100)
        return self.below20[num // 100] + " Hundred" + (" " + rem if rem else "")

    def numberToWords(self, num: int) -> str:
        if num == 0:
            return "Zero"
        ans = ""
        i = 0
        while num > 0:
            chunk = num % 1000
            if chunk != 0:
                part = self.helper(chunk)
                if self.thousands[i]:
                    part = part + " " + self.thousands[i]
                ans = part + (" " + ans if ans else "")
            num //= 1000
            i += 1
        return ans
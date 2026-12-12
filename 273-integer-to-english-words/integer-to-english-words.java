class Solution {
    static String[] below20 = {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};

    static String[] tens = {"", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};
    
    static String[] thousands = {"", "Thousand", "Million", "Billion"};

    public static String helper(int num){
        if(num == 0) return "";
        if(num < 20) return below20[num];
        if(num < 100) return tens[num / 10] + (num % 10 != 0 ? " " + helper(num % 10) : "");
        return below20[num / 100] + " Hundred" + (num % 100 != 0 ? " " + helper(num % 100) : "");
    }

    public String numberToWords(int num) {
        if(num == 0) return "Zero";
        StringBuilder ans = new StringBuilder("");
        int i = 0;
        
        while(num > 0){
            int chunk = num % 1000;
            if(chunk != 0){
                String part = helper(chunk) + (thousands[i].isEmpty() ? "" : " " + thousands[i]);
                if(ans.isEmpty()) ans.append(part);
                else ans.insert(0, part + " ");
            }
            num /= 1000;
            i++;
        }
        return ans.toString();
    }
}
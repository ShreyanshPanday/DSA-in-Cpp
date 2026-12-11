class Solution {
    public String intToRoman(int num) {
        int[] integers = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] romans = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
        StringBuilder romanValue = new StringBuilder("");
        for(int i = 0; i < 13; i++){
            if(num == 0) break;
            while(num >= integers[i]){
                romanValue.append(romans[i]);
                num -= integers[i];
            }
        }
        return romanValue.toString();
    }
}
class Solution {
private:
    int check(int num, int digit) {
        int count = 0;
        while(num != 0){
            int val = num % 10;
            if(val == digit) count++;
            num /= 10;
        }
        return count;
    }
public:
    int countDigitOccurrences(vector<int>& nums, int digit) {
        int totalAppearances = 0;
        for(int num : nums){
            totalAppearances += check(num, digit);
        }
        return totalAppearances;
    }
};
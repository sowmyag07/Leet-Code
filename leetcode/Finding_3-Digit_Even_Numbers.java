import java.util.HashSet;
class Solution {
    public int[] findEvenNumbers(int[] digits) {
        HashSet<Integer> set = new HashSet<>();
        for(int i = 0; i < digits.length; i ++){
            for(int j = 0 ; j < digits.length; j++){
                for(int k = 0  ; k < digits.length; k++){
                    if(i == j || j == k || k == i){
                        continue;
                    }
                    if(digits[i] == 0){
                        continue;
                    }
                    if(digits[k] %2 != 0){
                        continue;
                    }
                    int num = digits[i] * 100
                            + digits[j] * 10
                            + digits[k] ;
                    set.add(num);
                }
                
                
                       
                       

            }
        }
        int[] ans = set.stream().mapToInt(Integer::intValue).toArray();
        Arrays.sort(ans);
        return ans;
    }
}
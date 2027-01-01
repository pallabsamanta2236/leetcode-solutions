class Solution {
    public int[] twoSum(int[] numbers, int target) {
        // Map<Integer, Integer> map = new HashMap<>();
        // for(int i =0; i< numbers.length; i++){

        //     int lookingele = target - numbers[i];
        //     if(map.containsKey(lookingele)){
        //         return new int[]{map.get(lookingele) + 1, i + 1};
        //     }
        //     map.put(numbers[i], i);
        // }
        // return new int[]{-1,-1};

        int left = 0;
        int right = numbers.length -1;

        while(left< right){
            int sum = numbers[left] + numbers[right];

            if(sum == target){
                return new int[]{left+1, right +1};
            }else if(sum < target){
                left++;
            }else{
                right--;
            }
        }
        return new int[]{-1,-1};
    }
}
class Solution {
    public void nextPermutation(int[] nums) {
    
    int bp=-1;
     for(int i =nums.length-1;i >0;i--){
        if(nums[i]>nums[i-1]){
           bp = i-1;
           break; 
        }
     }
     if(bp ==-1){
        Arrays.sort(nums);
        return;
     }
     for(int i = nums.length-1;i>bp;i--){
         if(nums[i]>nums[bp]){
            int temp = nums[bp];
            nums[bp]=nums[i];
            nums[i]=temp;

            break;
        }
     }
     int l = bp+1;
     int r = nums.length-1;
     while(l<r){
        int temp = nums[l];
        nums[l] = nums[r];
        nums[r] = temp;

        l++;
        r--;
     }

    }
}
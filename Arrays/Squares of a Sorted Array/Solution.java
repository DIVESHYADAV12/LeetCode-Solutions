class Solution {
    public int[] sortedSquares(int[] nums) {
      int[] result = new int[nums.length];
      int i = 0;
      int j = nums.length-1;
      int index = nums.length-1;
      while(j>=i){
        int lfsq = nums[i]*nums[i];
        int rtsq = nums[j]*nums[j];
        if(lfsq>rtsq){
            result[index]=lfsq;
            i++;
        }
        else{
            result[index]=rtsq;
            j--;
        }
        index--;
      }
      return result;  
    }
}

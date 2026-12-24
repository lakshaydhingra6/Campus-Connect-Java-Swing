
class Solution {
    public int[] sortedSquares(int[] nums) 
    {
        int[] num1= new int[nums.length];
        int i=0, j=nums.length-1;
        for(int k=nums.length-1;k>=0;k--)
        {
            if(Math.abs(nums[i])>Math.abs(nums[j]))
            {
                num1[k]=nums[i]*nums[i];
                i++;
            }
            else
            {
                num1[k]=nums[j]*nums[j];
                j--;
            }
        }
        return num1;
    }
}

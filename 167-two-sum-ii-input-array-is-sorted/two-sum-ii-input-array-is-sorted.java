class Solution {
    public int[] twoSum(int[] numbers, int target) 
    {
        int n=numbers.length;
        int f=0;
        int l=n-1;
        for(int i=0;i<n-1;i++)
        {
            if(numbers[f]+numbers[l]>target)
            {
                l--;
            }
            else if(numbers[f]+numbers[l]<target)
                {
                    f++;
                }
                else if(numbers[f]+numbers[l]==target)
            {
                break;
            }
        }     

        int[] nums ={f+1,l+1};  
        return nums;
    }
}
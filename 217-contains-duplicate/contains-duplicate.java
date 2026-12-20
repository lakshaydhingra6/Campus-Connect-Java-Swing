class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> number = new HashSet<Integer>();
        int n=0;
        for(int i=0;i<nums.length;i++)
        {
            if(number.contains(nums[i]))
            {
                n=1;
                break;
            }
            number.add(nums[i]);
            
        }
        if(n==1)
        {
            return true;
        }
        else 
        {
            return false;
        }

        
    }
}
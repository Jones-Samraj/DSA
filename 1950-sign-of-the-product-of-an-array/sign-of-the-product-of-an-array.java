class Solution {
    public int signFunc(int x, int y){
        if(y%2==0) return 1;
        else return -1;
    }
    public int arraySign(int[] nums) {
        int count1=0;
        int count2=0;
        for(int x : nums){
            if (x>0) count1++;
            else if(x<0) count2++;
            else return 0;
        }
        return signFunc(count1,count2);
    }
}
class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> cd = new HashSet<>();
        for(int check : nums){
            if(cd.contains(check)){
                return true;
            }
            cd.add(check);
        }
        return false;
    }
}
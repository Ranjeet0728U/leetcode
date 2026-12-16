class Solution {
    public int firstUniqueEven(int[] nums) {
        Set<Integer> repeated = new HashSet<>();
        Set<Integer> unique = new HashSet<>();
        
        for(int num : nums){

            if(unique.contains(num)){
                unique.remove(num);
                repeated.add(num);
            }else if(!repeated.contains(num) && num %2 == 0){
                unique.add(num);
            }
        }

        for(int num : nums){
            if(unique.contains(num)) return num;
        }

        return -1;
    }
}
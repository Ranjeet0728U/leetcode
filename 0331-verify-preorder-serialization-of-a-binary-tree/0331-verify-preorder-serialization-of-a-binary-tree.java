class Solution {
    public boolean isValidSerialization(String preorder) {
        String[] tree = preorder.split(",");

        int child = 1;

        for(String node : tree){
            if(child == 0) return false;

            if(node.equals("#")) child--;
            
            else child++;
        }

        return child == 0;
    }
}
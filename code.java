//3477. Fruits Into Baskets II in java....


class Solution {
    public int numOfUnplacedFruits(int[] fruits, int[] baskets) {
        int n = fruits.length;
        int m = n;
        boolean[] check = new boolean[n];
        for(int x: fruits){
             for(int i = 0; i<n; i++){
                if(baskets[i]>=x && check[i]==false){
                   m--;
                   check[i]=true;
                   break;
                }
             }

             
        }
        return m;
    }
}
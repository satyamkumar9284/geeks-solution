class Solution {
    public int findMin(int n) {
        // code here
        int[] coins= {10,5,2,1};
                int c=0;

                for(int i=0; i<coins.length;i++){
                    c= c + n/coins[i];
                    n= n%coins[i];
                }
                return c;
    }
}

class Solution {
    public int maxChildren(int[] greed, int[] cookie) {
        // code here
        Arrays.sort(greed);
         Arrays.sort(cookie);
         int i=0;
                for(int j=0;j<cookie.length && i<greed.length;j++){
                    if(cookie[j] >= greed[i]){
                        i++;
                    }
                }
                return i;
    }
}
class Solution {
    public int findCenter(int[][] edges) {
        int n=edges.length;
        // int[] out=new int[n+1];
        int[] in=new int[n+2];
        for(int[] t:edges){
            in[t[0]]++;
            in[t[1]]++;
        }
        for(int i=1;i<=n+1;i++){
            if(in[i]==n){
                return i;
            }
        }
        return -1;
    }
}
class Solution {
    public List<Integer> genRow(int row){
        int ans=1;
        List<Integer> res=new ArrayList<>();
        res.add(ans);
        for(int i=1;i<row;i++){
            ans=ans*(row-i);
            ans/=i;
            res.add(ans);
        }
        return res;
    }
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> res=new ArrayList<>();
        for(int i=1;i<=numRows;i++){
            res.add(genRow(i));
        }
        return res;
    }
}
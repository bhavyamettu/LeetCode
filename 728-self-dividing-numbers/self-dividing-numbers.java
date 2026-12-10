class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        ArrayList<Integer> res = new ArrayList<>();
        for(int i = left;i<=right;i++){
            boolean r = true;
            int t =i;
            while(t!=0){
                int rem = t%10;
                if(rem==0 || i%rem != 0){
                    r = false;
                }
                t=t/10;
            }
            if(r){
                res.add(i);
            }
        }
        return res; 
        
    }
}
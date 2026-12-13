class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] res=new int[k];
        Map<Integer,Integer> mp=new HashMap<>();
        for(int n:nums)
        {
            mp.put(n,mp.getOrDefault(n,0)+1);
        }
        List<Integer> list=new ArrayList<>(mp.keySet());
        list.sort((a, b) ->
    Integer.compare(mp.get(b), mp.get(a))
);
        for(int i=0;i<k;i++)
        {
            res[i]=list.get(i);
        }
        return res;
    }
}

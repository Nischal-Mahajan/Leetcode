class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq= new PriorityQueue<>(Collections.reverseOrder());
        for(int weight:stones){
            pq.add(weight);
        }
        while(pq.size()>1){
            int res1=pq.remove();
            int res2=pq.remove();
            if(res1>=res2){
                pq.add(res1-res2);
            }
        }
        return pq.peek();
    }
}
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] op = new int[k];
        Map<Integer,Integer> nf = new HashMap<>();
        for(int num : nums){
            nf.merge(num, 1, Integer::sum);
        }
        PriorityQueue<Map.Entry<Integer, Integer>> heap = new PriorityQueue<>((a,b) -> a.getValue() - b.getValue());
        for(Map.Entry<Integer, Integer> e : nf.entrySet()){
            heap.offer(e);
            if (heap.size() > k) heap.poll();
        }

        for(int i = 0; i < k; i++){
            op[i] = heap.poll().getKey();
        }

        return op;
    }
}

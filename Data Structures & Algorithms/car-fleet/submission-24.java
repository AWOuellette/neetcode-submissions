class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = 0;
        double max = Double.NEGATIVE_INFINITY;
        List<int[]> cars = new ArrayList<>();
        Deque<Double> d = new ArrayDeque<>();

        for(int i = 0; i < position.length; i++){
            cars.add(new int[]{position[i], speed[i]});
        }

        cars.sort(Comparator.comparingInt((int[] a) -> a[0]).reversed());

        for(int[] c : cars){
            double t = (target - c[0]) / (double)c[1];
            if(t == Double.NEGATIVE_INFINITY){
                max = t;
                n++;
            }else if(max < t){
                n++;
                max = t;
            }
        }

        return n;
    }
}
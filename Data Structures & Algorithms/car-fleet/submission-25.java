class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = 0;
        List<int[]> cars = new ArrayList<>();
        Deque<Double> d = new ArrayDeque<>();

        for(int i = 0; i < position.length; i++){
            cars.add(new int[]{position[i], speed[i]});
        }

        cars.sort(Comparator.comparingInt((int[] a) -> a[0]).reversed());

        for(int[] c : cars){
            double t = (target - c[0]) / (double)c[1];
            if(d.isEmpty()){
                d.push(t);
                n++;
            }else if(d.peek() < t){
                n++;
                d.push(t);
            }
        }

        return n;
    }
}
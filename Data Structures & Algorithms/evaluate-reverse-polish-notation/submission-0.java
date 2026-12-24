class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> d = new ArrayDeque<>();
        int arg1;
        int arg2;

        for(String s : tokens){
            switch (s) {
                case "+" -> {
                    arg2 = d.pop();
                    arg1 = d.pop();

                    d.push(arg1 + arg2);
                }
                case "-" -> {
                    arg2 = d.pop();
                    arg1 = d.pop();

                    d.push(arg1 - arg2);
                }
                case "*" -> {
                    arg2 = d.pop();
                    arg1 = d.pop();

                    d.push(arg1 * arg2);
                }
                case "/" -> {
                    arg2 = d.pop();
                    arg1 = d.pop();

                    d.push(arg1 / arg2);
                }
                default -> d.push(Integer.parseInt(s));
            }
        }

        return d.peek();
    }
}

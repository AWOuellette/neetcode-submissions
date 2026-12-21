class MinStack {

    PriorityQueue<Integer> q;
    PriorityQueue<Integer> o;
    Stack<Integer> s;
    Integer temp;

    public MinStack() {
        q = new PriorityQueue<>();
        o = new PriorityQueue<>();
        s = new Stack<>();
    }
    
    public void push(int val) {
        q.add(val);
        s.push(val);
    }
    
    public void pop() {
        temp = s.pop();
        if(temp.equals(q.peek())) q.poll();
        else o.add(temp);
    }
    
    public int top() {
        return s.peek();
    }
    
    public int getMin() {
        while(q.peek().equals(o.peek())){
            q.poll();
            o.poll();
        }
        return q.peek();
    }
}

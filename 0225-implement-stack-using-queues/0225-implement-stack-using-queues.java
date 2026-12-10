class MyStack {
    Queue<Integer> q;
    public MyStack() { //constructor
        q = new LinkedList<>();
    }
    
    public void push(int x) {
        q.add(x);
        int n = q.size();
        for(int i = 0; i < n - 1; i++){
            int first = q.remove();
            q.add(first); // add first element to last so that it behaves like stack
        }
    }
    
    public int pop() {
        return q.remove();
    }
    
    public int top() {
        return q.peek();
    }
    
    public boolean empty() {
        return q.isEmpty();
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */
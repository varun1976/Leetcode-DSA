class MyStack {
    private Queue<Integer> q;
    private int size;

    public MyStack() {
        q=new LinkedList<>();
        size=0;
    }
    
    public void push(int x) {
        q.add(x);
        for(int i=0;i<size;i++) q.add(q.poll());
        size++;
    }
    
    public int pop() {
        size--;
        return q.poll();
    }
    
    public int top() {
        return q.peek();
    }
    
    public boolean empty() {
        return size==0;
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
class MinStack {
    ArrayList<Integer> stackList = new ArrayList<>();
    List<Integer> sortedList = new LinkedList<>();

    int elements = 0;

    public MinStack() { 
    }
    
    public void push(int val) {
        stackList.add(val);
        
        if (elements != 0) {
            sortedList.add(Math.min(val, sortedList.get(elements - 1)));
        } else {
            sortedList.add(val);
        }
    
        elements++;
    }
    
    public void pop() {
        stackList.remove(elements - 1);
        sortedList.remove(elements - 1);
        elements--;
    }
    
    public int top() {
        return stackList.get(elements - 1);
    }
    
    public int getMin() {
        return sortedList.get(elements - 1);
    }
}

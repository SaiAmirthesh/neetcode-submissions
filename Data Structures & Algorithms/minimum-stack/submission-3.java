class MinStack {
    ArrayList<Integer>arr;  
    public MinStack() {
        arr = new ArrayList<>();
    }
    
    public void push(int val) {
        arr.add(val);
        return;
    }
    
    public void pop() {
        int x = arr.remove(arr.size()-1);
    }
    
    public int top() {
        return arr.get(arr.size()-1);
    }
    
    public int getMin() {
        int min = Integer.MAX_VALUE;
        for(int i=0;i<arr.size();i++){
            min = Math.min(min,arr.get(i));
        }        
        return min;
    }
}

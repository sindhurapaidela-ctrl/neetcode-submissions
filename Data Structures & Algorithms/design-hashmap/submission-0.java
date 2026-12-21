class MyHashMap {
    int keys[];
    int values[];
    boolean contain[];
    public MyHashMap() {
        keys = new int[1000001];
        values = new int[1000001];
        contain = new boolean[1000001];
    }
    
    public void put(int key, int value) {
        keys[key] = key;
        values[key] = value;
        contain[key] = true;
    }
    
    public int get(int key) {
        if(contain[key])
         return values[key];
        return -1;
    }
    
    public void remove(int key) {
        keys[key] = 0;
        values[key] = 0;
        contain[key] = false;
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */
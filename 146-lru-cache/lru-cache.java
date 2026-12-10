class LRUCache {

    HashMap<Integer, Integer> map;
    List<Integer> list;
    int capacity;

    public LRUCache(int capacity) {
        map = new HashMap<>();
        list = new ArrayList<>();
        this.capacity = capacity;
    }
    
    public int get(int key) {

        if(map.containsKey(key)){
            list.remove(Integer.valueOf(key));
            list.add(key);
           // System.out.println(map.get(key));
            return map.get(key);
        }
        else{
            //System.out.println(-1);
            return -1;
        }
    }
    
    public void put(int key, int value) {
        if(!map.containsKey(key) && map.size() >= capacity){
            //System.out.println("Ji");
            map.remove(list.get(0));
            list.remove(0);
        }
        if(map.containsKey(key)){
            list.remove(Integer.valueOf(key));
        }
        list.add(key);
        map.put(key, value);
        
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */
import java.util.*;

class LRUCache {
    int cap;
    HashMap<Integer, Integer> hm;
    Deque<Integer> dq;

    LRUCache(int cap) {
        this.cap = cap;
        this.hm = new HashMap<>();
        this.dq = new LinkedList<>();
    }

    public int get(int key) {
        if (hm.containsKey(key)) {
            dq.remove(key);         
            dq.offerLast(key);
            return hm.get(key);
        } else {
            return -1;
        }
    }

    public void put(int key, int value) {
        if(hm.size()<cap){
        if (hm.containsKey(key)) {
            hm.put(key, value);
            dq.remove(key);
            dq.offerLast(key);
        }
        else
        {
             hm.put(key, value);
            dq.offerLast(key);
        }
        }
        else {
            if(hm.containsKey(key))
            {
                hm.put(key,value);
                dq.remove(key);
                dq.addLast(key);
            }
            else{
                int x=dq.pollFirst(); 
                hm.remove(x);
            hm.put(key, value);
            dq.offerLast(key);
        }
    }
}
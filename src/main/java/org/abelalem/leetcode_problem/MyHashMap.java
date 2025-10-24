package org.abelalem.leetcode_problem;

// 706. Design HashMap
public class MyHashMap {
    static class LinkedList {
        public Integer key;
        public Integer value;
        public LinkedList next;
        public LinkedList prev;

        public LinkedList(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    LinkedList[] hashMaps;

    public MyHashMap() {
        hashMaps = new LinkedList[2];
    }

    public void put(int key, int value) {
        int index = key % hashMaps.length;
        LinkedList hashMap = new LinkedList(key, value);

        if(hashMaps[index] == null) {
            hashMaps[index] = hashMap;
        }
        else {
            LinkedList prevHashMap;
            LinkedList tmpHashMap = hashMaps[index];

            do {
                if(tmpHashMap.key == key) {
                    tmpHashMap.value = value;
                    return;
                }

                prevHashMap = tmpHashMap;
                tmpHashMap = tmpHashMap.next;
            } while(tmpHashMap != null);

            prevHashMap.next = hashMap;
            hashMap.prev = prevHashMap;
        }
    }

    public int get(int key) {
        int index = key % hashMaps.length;

        if(hashMaps[index] == null) {
            return -1;
        }

        LinkedList hashMap = hashMaps[index];

        do {
            if(hashMap.key == key) {
                return hashMap.value;
            }

            hashMap = hashMap.next;
        } while(hashMap != null);

        return -1;
    }

    public void remove(int key) {
        int index = key % hashMaps.length;

        if(hashMaps[index] == null) {
            return;
        }
        else {
            LinkedList hashMap = hashMaps[index];

            do {
                if(hashMap.key == key) {
                    if(hashMap.prev == null && hashMap.next == null) {
                        hashMaps[index] = null;
                    }
                    else if(hashMap.prev == null) {
                        hashMap.next.prev = null;
                        hashMaps[index] = hashMap.next;
                    }
                    else if(hashMap.next == null) {
                        hashMap.prev.next = null;
                    }
                    else {
                        hashMap.prev.next = hashMap.next;
                        hashMap.next.prev = hashMap.prev;
                    }
                }

                hashMap = hashMap.next;
            } while(hashMap != null);
        }
    }
}

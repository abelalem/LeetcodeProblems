package org.abelalem.leetcode_problem;

// 705. Design HashSet
public class MyHashSet {
    static class LinkedList {
        public Integer key = null;
        public LinkedList next = null;
        public LinkedList prev = null;
    }

    LinkedList[] hashSets;

    public MyHashSet() {
        hashSets = new LinkedList[1024];
    }

    public void add(int key) {
        int index = key % hashSets.length;
        LinkedList hashSet = new LinkedList();
        hashSet.key = key;

        if(hashSets[index] == null) {
            hashSets[index] = hashSet;
        }
        else {
            LinkedList tmpHashSet = hashSets[index];
            if(tmpHashSet.key == key) {
                return;
            }
            while(tmpHashSet.next != null) {
                tmpHashSet = tmpHashSet.next;

                if(tmpHashSet.key == key) {
                    return;
                }
            }
            tmpHashSet.next = hashSet;
            hashSet.prev = tmpHashSet;
        }
    }

    public void remove(int key) {
        int index = key % hashSets.length;

        if(hashSets[index] == null) {
            return;
        }
        else if(hashSets[index].key == key && hashSets[index].next == null) {
            hashSets[index] = null;
        }
        else {
            LinkedList hashSet = hashSets[index];

            do {
                if(hashSet.key == key) {
                    if(hashSet.prev == null) {
                        hashSet.next.prev = null;
                        hashSets[index] = hashSet.next;
                        return;
                    }
                    else if(hashSet.next == null) {
                        hashSet.prev.next = null;
                        return;
                    }
                    else {
                        hashSet.prev.next = hashSet.next;
                        hashSet.next.prev = hashSet.prev;
                        return;
                    }
                }
                hashSet = hashSet.next;
            } while(hashSet != null);
        }
    }

    public boolean contains(int key) {
        int index = key % hashSets.length;

        if(hashSets[index] != null) {
            LinkedList hashSet = hashSets[index];

            do {
                if(hashSet.key == key) {
                    return true;
                }

                hashSet = hashSet.next;
            } while(hashSet != null);
        }

        return false;
    }
}

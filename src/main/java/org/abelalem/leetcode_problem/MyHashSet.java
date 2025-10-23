package org.abelalem.leetcode_problem;

// 705. Design HashSet
public class MyHashSet {
    Integer[] hashValues;
    int count;
    int lastIndex;

    public MyHashSet() {
        lastIndex = -1;
        count = 0;
        hashValues = new Integer[2];
    }

    public void add(int key) {
        int index = indexOf(key);

        if (index == -1) {
            hashValues[count] = key;
            lastIndex = count;
            count++;
        }

        sortHashSet();

        growHashSet();
    }

    public void remove(int key) {
        int index = indexOf(key);

        if(index == -1) {
            return;
        }

        if(index == hashValues.length - 1) {
            hashValues[index] = null;
        }
        else {
            for(int i = index; i < hashValues.length - 1; i++) {
                if(hashValues[i] == null) {
                    break;
                }
                hashValues[i] = hashValues[i + 1];
            }
        }

        lastIndex--;
        count--;
    }

    public boolean contains(int key) {
        int index = indexOf(key);
        return index >= 0;
    }

    private void sortHashSet() {
        if(lastIndex == 0) {
            return;
        }

        int left = 0;
        int right = lastIndex - 1;
        int mid = (right + left)/2;

        if(hashValues[left] >= hashValues[lastIndex]) {
            insertElementAt(hashValues[lastIndex], left);
            return;
        }
        else if(hashValues[right] <= hashValues[lastIndex]) {
            return;
        }

        while(left < right) {
            if(hashValues[mid] >= hashValues[lastIndex] && hashValues[mid + 1] <= hashValues[lastIndex]) {
                insertElementAt(hashValues[lastIndex], left);
                break;
            }
            else if(hashValues[mid] > hashValues[lastIndex]) {
                right = mid - 1;
            }
            else if(hashValues[mid] < hashValues[lastIndex]) {
                left = mid + 1;
            }

            mid = (right + left)/2;
        }

        if(hashValues[left] >= hashValues[lastIndex]) {
            insertElementAt(hashValues[lastIndex], left);
        }
        else {
            insertElementAt(hashValues[lastIndex], left + 1);
        }
    }

    private void insertElementAt(int key, int index) {
        int tmpValue = hashValues[index];
        hashValues[index] = key;
        for(int i = lastIndex; i > index + 1; i--) {
            hashValues[i] = hashValues[i - 1];
        }
        hashValues[index + 1] = tmpValue;
    }

    private void growHashSet() {
        if (count < hashValues.length) {
            return;
        }

        Integer[] tmpHashValues = new Integer[(int) Math.ceil(count + (1.25 * count))];

        System.arraycopy(hashValues, 0, tmpHashValues, 0, hashValues.length);

        for (int i = hashValues.length; i < tmpHashValues.length; i++) {
            tmpHashValues[i] = null;
        }

        hashValues = tmpHashValues;
    }

    private int indexOf(int key) {
        int left = 0;
        int right = count;
        int mid = (right + left)/2;

        while(left < right) {
            if(hashValues[mid] > key) {
                right = mid - 1;
            }
            else if(hashValues[mid] < key) {
                left = mid + 1;
            }
            else {
                return mid;
            }

            mid = (right + left)/2;
        }

        if(hashValues[left] != null && hashValues[left] == key) {
            return left;
        }

        return -1;
    }
}

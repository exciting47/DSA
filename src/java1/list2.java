package java1;

public interface list2 <E>{
    void clear();
    int size();
    boolean isEmpty();
    E set (int index,E element);
    void add(int index,E element);
    E remove(int index);
    int indexOf(E element);
}
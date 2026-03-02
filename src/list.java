

public interface list <E>{
    void clear();
    int size();
    boolean isEmpty();
    E set (int index,E element);
    void add(int index,E element);
    E remove(int index);
    int indexOf(E element);
}

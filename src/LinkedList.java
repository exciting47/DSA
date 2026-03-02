import java1.list2;

public abstract class LinkedList<E> implements list2<E> {
    private int size;
    private Node<E> first;
    private static class Node<E>{//内部类
        E element;
        Node<E> next;
        public Node(E element,Node<E> next){
            this.element=element;
            this.next=next;
        }
    }
}

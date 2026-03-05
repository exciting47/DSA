package java1;


    public abstract class LinkedList_java<E> implements list2<E> {
        private int size;
        private Node<E> first;
        private Node<E> last;
        private static class Node<E>{//内部类
            Node<E> prev;
            E element;
            Node<E> next;

            public Node(Node<E> prev,E element, Node<E> next){
                this.element=element;
                this.next=next;
                this.prev=prev;
            }
        }
        @Override
        public void clear(){
            size=0;
            first=null;
            last=null;
        }
        @Override
        public E get(int index){
            return node(index).element;
        }
        @Override
        public E set(int index,E element){
            Node<E> node=node(index);
            E old=node.element;
            node.element=element;
            return old;
        }
        @Override
        public void add(int index,E element){
            rangeCheckForAdd(index);
            if(index==size){
                Node<E> oldlast=last;//oldlast是原本最后一个
                last=new Node<>(last,element,null);//之前的last就是原本最后一个节点,新加的prev指向上一个last
                if(oldlast==null){
                    first=last;
                }else{
                    oldlast.next=last;
                }
            }else{
                Node<E> next =node(index);//新加节点的下一个是原本这个位置的节点,所以next就是原本的节点
                Node<E> prev=next.prev;//新加节点的上一个是原本这个位置节点的上一个，所以prev就是原本上一个节点
                Node<E> node= new Node<>(prev,element,next);//创建新节点
                next.prev=node;//原本index处结点的上一个是新建节点
                if(prev==null){//index==0
                    first=node;
                }else{
                    prev.next=node;//同理，连线
                }
            }
            size++;
        }

        @Override
        public E remove(int index){
            rangeCheck(index);
            Node<E> node=node(index);
            Node<E> prev=node.prev;
            Node<E> next=node.next;

            if(prev==null){//index==0
                first=next;
            }else{
                prev.next=next;
            }
            if(next==null){//index=size-1
                last=prev;
            }else{
                next.prev=prev;
            }
            size--;
        }
        @Override
        public int indexOf(E element){
            if(element ==null) {
                Node<E> node=first;
                for (int i = 0; i < size; i++) {
                    if (node.element == null) return i;
                    node=node.next;
                }
            }else{
                for(int i=0;i<size;i++){
                    if(element.equals(node.element)) return i;
                }
            }
            return ELEMENT_NOT_FOUND;
        }
        private Node<E> node(int index) {
            rangeCheck(index);
            if(index<(size>>1)) {
                Node<E> node = first;
                for (int i = 0; i < index; i++) {
                    node = node.next;
                }
                return node;
            }
                else{
                    for(int i=size-1;i>index;i--){
                        node=node.prev;
            }
                       return node;
            }
        }


}

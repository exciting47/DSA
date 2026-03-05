package java1;

//import com.sun.javaws.IconUtil;
//import org.omg.CORBA.Object;

public  class ArrayList_move<E> implements list2<E> {
    private int size;
    private E[] elements;
    private static final int CAPACITY=10;
    private static final int ELEMENT_NOT_FOUND=-1;

    public ArrayList_move(int capacity){
        capacity = (capacity<CAPACITY)?CAPACITY:capacity;//一定要判断
        elements=(E[])new Object[capacity];
    }//构造函数
    //所有类都继承java.lang.Object

    public ArrayList_move(){
       //elements=new int [CAPACITY];
        this(CAPACITY);//构造函数相互调用用this实现
    }//默认构造函数

    public boolean isEmpty(){
        return size==0;
    }

    public E get(int index){
        rangeCheck(index);
        return elements[index];
    }

    public E set(int index,E  element){
       rangeCheck(index);
        E old=elements[index];
        elements[index]=element;
        return old;//方便知道原来是什么
    }

    public int indexOf(E element){
        if(element ==null) {
            for (int i = 0; i < size; i++) {
                if (elements[i] == null) return i;
            }
        }else{
            for(int i=0;i<size;i++){
                if(element.equals(elements[i])) return i;//需要在具体情况下重写。 Integer重写了的
            }
        }
        return ELEMENT_NOT_FOUND;
    }

    private void ensureCapacity(int capacity){
        int oldCapacity =elements.length;
        if(oldCapacity>= capacity) return;
        //乘1.5 位运算，>>1是除以2;<<1是乘以2
        int newCapacity=oldCapacity+(oldCapacity>>1);
        E[] newElements=(E[]) new Object[newCapacity];
        for(int i=0;i<size;i++){
            newElements[i]=elements[i];
        }
        elements=newElements;
        System.out.println(oldCapacity+"扩容为"+newCapacity);
    }

    private void outofBounds(int index){
        throw new ArrayIndexOutOfBoundsException("Index:"+index+", Size:"+size);
    }

    private void rangeCheck(int index){
        if(index<0 ||index>=size)
           outofBounds(index);
    }

    private void rangeCheckForAdd(int index){
        if(index<0 || index>size){
            outofBounds(index);
        }
    }
    public boolean contains(E element){
        return indexOf(element) != ELEMENT_NOT_FOUND;
    }

    public void clear(){
        for(int i=0;i<size;i++){
            elements[i]=null;
        }//提醒回收垃圾 System.gc();
        size=0;
    }

    public void add(E element){
       // elements[size++]=element;
        add(size,element);
    }//最后加一个

    //指定位置加一个
    public void add(int index,E element){
       rangeCheckForAdd(index);
       ensureCapacity(size+1);
        for(int i=size-1;i>=index;i--)
            elements[i+1]=elements[i];
        elements[index]=null;
        size++;
    }

    public E remove(int index){
        rangeCheck(index);
        E old=elements[index];
        for(int i=index;i<size-1;i++){
            elements[i-1]=elements[i];
        }
        elements[--size]=null;
        return old;
    }
//缩容一半
private void trim(){
        int capacity=elements.length;
        if(size>=(capacity>>1) ) return;

        int newCapacity= capacity>>1;
        E[] newElements=(E[])new Object[newCapacity];
        for(int i =0;i<size;i++){
            newElements[i]=elements[i];
        }
        elements=newElements;

}




    @Override//打印
    public String toString() {
        StringBuilder string =new StringBuilder();
        string.append("size=").append(size).append(",[");
        for(int i=0;i<size-1;i++){
            string.append(elements[i]).append(",");
        }
        string.append(elements[size-1]).append("]");
        return string.toString();
    }
}



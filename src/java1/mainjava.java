package java1;
/*
1.事后统计法（不好
2.
正确性，可读性，健壮性（不合理输入的处理能力
时间复杂度time complexity
空间复杂度space complexity
连续多次复杂度比较低，又会有复杂度较高的时候，使用均摊复杂度
Big O法：忽略常数->O(1)，系数，低阶；对数省略底数为log ; n*log n +log n为n*log n)
O(1)<O(logn)<O(n)<O(nlogn)<O(n^2)<O(n^3)<O(2^n)<O(n!)<O(n^n)

数据结构：
线性结构：线性表（数组，链表，栈，队列，哈希表
树形结构：二叉树，AVL树，红黑树，B树，堆，Trie，哈夫曼树，并查集
图形结构：邻接矩阵，邻接表
 */

public class mainjava {
    //斐波拉契

    //O(2^n)
    public static int fib2(int n){
        if(n<=1) return n;
        return fib1(n-1)+fib2(n-2);
    }
    //O(n)
    public static int fib1(int n){
        if(n<=1) return n;
        int first=0;
        int second=1;
        for(int i=0;i<n-1;i++){
            int sum=first+second;
            first=second;
            second=sum;
        }
        return second;
    }

    public static int fib3(int n){
        if(n<=1) return n;
        int first=0;
        int second=1;
        while(--n >0)
        {
            second +=first;
            first =second-first;
        }
        return second;
    }

    public static void main(String[] args) {
        //System.out.println(fib2(0));
       // System.out.println(fib2(3));
       // System.out.println(fib2(15) );
       // System.out.println(fib1(199));

       //int -> Integer
        ArrayList_move<Integer> list=new ArrayList_move<>();
        //list.get(19);
        list.add(1);
        list.add(2);
        list.add(22);
        list.add(99);
        list.add(4,55);
        list.add(7);
        list.add(8);
        list.add(8);
        list.add(8);
        list.add(8);
        list.add(8);



        System.out.println(list);
    }
}



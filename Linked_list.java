public class Linked_list {
    static class node {
        int data;
        node next;

        node(int data) {
            this.data = data;
            this.next = null;
        }

    }

    public static node head;
    public static node tail;
    public static int size;

    static void add_first(int data){
        node newnode=new node(data);
        size++;
        if(head==null){
            head=tail=newnode;
            return;
        }
        newnode.next=head;
        head=newnode;
    }
    static void add_last(int data){
        node newnode=new node(data);
        size++;
        if(head==null){
            head=tail=newnode;
            return;
        }
        tail.next=newnode;
        tail=newnode;
    }

    static void print(){
        if(head==null){
            System.out.println("linked list is empty:");
            System.out.println("sorry nothing to print");
            return;
        }
        node temp=head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.print("null");
    }

    static void add(int idx,int data){
        if(idx==0){
            add_first(data);
            return;
        }
        node temp=head;
        size++;
        int i=0;
        node newnode=new node(data);
        while(i<idx-1){
            temp=temp.next;
            i++;
        }
        newnode.next=temp.next;
        temp.next=newnode;
    }

    static void remove_first(){
        if(size==0){
            System.out.println("linked list is empty:");
            System.out.println("sorry nothing to delete");
            return;
        }
        else if(size==1){
            head=tail=null;
            size=0;
            return;
        }
        size--;
        head=head.next;
    }

    static void remove_last(){
        if(size==0){
            System.out.println("linked list is empty:");
            System.out.println("sorry nothing to delete");
            return;
        }
        else if(size==1){
            head=tail=null;
            size=0;
            return;
        }
        size--;
        node temp=head;
        for(int i=0;i<size-1;i++){
            temp=temp.next;
        }
        temp.next=null;
        tail=temp;
    }

    static int search(int key){
        node temp=head;
        int i=0;
        while(temp!=null){
            if(temp.data==key){
                return i;
            }
            temp=temp.next;
            i++;
        }
        return -1;
    }

    public static void main(String[] args) {
        Linked_list l1=new Linked_list();
        l1.add_first(2);
        l1.add_first(1);
        l1.add_last(3);
        l1.add_last(4);
        l1.add(0, 5);
        l1.add(1, 6);
        l1.add(1, 8);
        l1.print();
        System.out.println();
        l1.remove_last();
        l1.print();
    }
}
public class Linked_list {
    static class node {
        int data;
        node next;

        node(int data) {
            this.data = data;
            this.next = null;
        }

    }

    static node head;
    static node tail;
    static void add_first(int data){
        node newnode=new node(data);
        if(head==null){
            head=tail=newnode;
            return;
        }
        newnode.next=head;
        head=newnode;
    }
    static void add_last(int data){
        node newnode=new node(data);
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
        int i=0;
        node newnode=new node(data);
        while(i<idx-1){
            temp=temp.next;
            i++;
        }
        newnode.next=temp.next;
        temp.next=newnode;
    }

    public static void main(String[] args) {
        Linked_list l1=new Linked_list();
        l1.add_first(2);
        l1.add_first(1);
        l1.add_last(3);
        l1.add_last(4);
        l1.add(0, 5);
        l1.add(1, 6);
        l1.print();
    }
}
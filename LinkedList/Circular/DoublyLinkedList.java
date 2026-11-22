package LinkedList.Circular;

public class DoublyLinkedList {

    class Node
    {
        int data;
        Node next;
        Node prev;

        public Node(int data)
        {
            this.data=data;
        }
    }

    Node head;

    public void insertBegin(int value)
    {
        Node newNode = new Node(value);
        if(head==null)
        {
            head=newNode;
            head.next=head;
            head.prev=head;
        }
        else
        {
            newNode.next=head;
            newNode.prev=head.prev;
            head.prev.next=newNode;
            head.prev=newNode;
            head=newNode;
        }
    }

    public void insertEnd(int value)
    {
        Node newNode = new Node(value);
        Node temp = head;
        do{
            temp=temp.next;
        }while(temp.next!=head);
        head.prev=newNode;
        temp.next=newNode;
        newNode.prev=temp;
        newNode.next=head;
    }

    public void insertAtPosition(int value, int position)
    {
         if (position == 1) {
            insertBegin(value);
            return;
        }
        Node newNode = new Node(value);
        Node temp = head;
        int count = 1;
        do{
            temp=temp.next;
            count++;
        }while(count<position-1 && temp.next!=head);

        newNode.next = temp.next;
        newNode.prev = temp;
        temp.next=newNode;
        temp.next.prev = newNode;
    }

    public void delete(int position)
    {
        Node temp = head;
        int count = 1;
        if(position==1)
        {
            if(head.next == head)
            {
                head = null;
            }
            else
            {
                Node last = head.prev;
                head = head.next;
                head.prev = last;
                last.next = head;
            }
            return;

        }

        do{
            temp=temp.next;
            count++;
        }while(count<position-1 && temp.next!=head);
        temp.next = temp.next.next;
        temp.next.prev=temp;
    }

    public void displayList()
    {
        Node temp = head;
        do{
            System.out.print(temp.data+"-");
            temp=temp.next;
        }while(temp!=head);
    }

    public static void main(String[] args) {
        DoublyLinkedList dl = new DoublyLinkedList();
        dl.insertBegin(10);
        dl.insertBegin(20);
        dl.insertBegin(30);
        dl.insertEnd(40);
        dl.insertBegin(100);
        dl.insertEnd(90);
        dl.insertAtPosition(101, 1);
        dl.delete(4);
        dl.displayList();
        
    }
    
}

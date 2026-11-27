public class singlyLinkedList {

    private Node head;
    private int count;

    public singlyLinkedList()
    {
        this.head = null;
        this.count = 0;
    }
    
    public void printAllNodes()
    {
        System.out.println();
        System.out.print("head -> ");
        // 1 - list is empty
        if (this.head == null)
        {
            System.out.print("null");
        }
        else
        {
            Node walker = this.head;
            while (walker != null)
            {
                System.out.print(walker.data + " -> ");
                walker = walker.next;
            }
            System.out.print("null");
        }   
    }
    
    void insertAtStart(int value)
    {
        Node newNode = new Node(value);
        // #1 - When list is empty
        if (this.head == null)
        {
            this.head = newNode;
        }
        else // #2 & 3 - when list has one or more nodes
        {
            newNode.next = this.head;
            this.head = newNode;
        }
        this.count++;
    }

    void insertAtEnd(int value)
    {
        Node newNode = new Node(value);

        // #1 When list is empty
        if (this.head == null)
        {
            this.head = newNode;
            return;
        }
        else
        {
            Node currentNode = this.head;
            while (currentNode.next != null)
            {
                currentNode = currentNode.next;
            }
            currentNode.next = newNode;
        }
    }

    void insertAtPosition(int value, int position)
    {
        if (position < 1 || position > this.count+1) {
            System.out.println("Invalid position");
            return;
        }

        if (position == 1) {
            this.insertAtStart(value);
            return;
        }

        if (position == this.count+1) {
            this.insertAtEnd(value);
            return;
        }

        Node currentNode = this.head;
        int count = 1;
        // Step 1 - create a new node
        Node newNode = new Node(value);

        // Step 2 - Take the currentNode to position-1 node
        while (count < position-1) {
            currentNode = currentNode.next;
            count++;
        }

        // We will come here only when it is valid position and we are between 
        //Step 3 
        newNode.next = currentNode.next;
        //Step 4
        currentNode.next = newNode;
        // Step 5
        this.count++;
    }

    boolean searchKey(int key)
    {
        Node currentNode = this.head;
        while (currentNode != null) {
            if (currentNode.data == key) {
                return true;
            }
            currentNode = currentNode.next;
        }
        return false;
    }
    void deleteAtStart()
    {
        if (this.head == null) {
            System.out.println("List is empty");
            return;
        }
        this.head = this.head.next;
        this.count--;
    }
    void deleteAtEnd()
    {
        if(this.head == null)
        {
            System.out.println("list is empty");
            return ;

        }
        if(this.head.next == null )
        {
            this.head=null;
            return;
        }
        Node walker=this.head;
        while(walker.next.next != null)
        {

            walker=walker.next;
        }
        walker.next=null;
        count--;
    }
    void deleteAtAnyPosition(int position)
    {
         if(position < 1 || position > this.count)
         {
            System.out.println("invlid position");
            return;
         }
         if(position == 1)
         {
            this.deleteAtStart();
            return;
         }
         if(position == this.count)
         {
            this.deleteAtEnd();
            return;
         }
         Node walker =this.head;
         count =1;
         while(count < position-1)
         {
            walker=walker.next;
         }
         walker.next.next =null;
         count--;
    }
    void createloop()
    {
        Node lastNode = this.head;
        while(lastNode.next != null)
        {
            lastNode=lastNode.next;
        }
        lastNode.next = this.head;
    }
    boolean isLoopPresent()
    {
        if(this.head == null)
        {
            return false;
        }
        if(this.head.next == null)
        {
            return false;
        }
        if(this.head.next == this.head)
        {
            return true;
        }

        Node slow=this.head;
        Node fast =this.head;
        boolean found =false;
        while(fast != null && fast.next !=null)
        {
             slow=slow.next;
            fast=fast.next.next;
            if(slow == fast)
            {
                found=true;  
                break; 
            }   
        }
        return found;
    }
    int returnMiddleNOde()
    {
        if(this.head == null)
        {
            return -1;
        }
        if(this.head.next == null)
        {
            return -1;
        }
        Node slow=this.head;
        Node fast =this.head;
        while(fast != null && fast.next !=null)
        {
            slow=slow.next;
            fast=fast.next.next;   
        }
        return slow.data;
    }
}

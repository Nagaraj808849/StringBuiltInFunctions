public class DSA
{
    public static void main(String[] args) {
            
            singlyLinkedList luckyNumbers = new singlyLinkedList();
            luckyNumbers.printAllNodes();
            luckyNumbers.insertAtPosition(10, 1);
            luckyNumbers.printAllNodes();
            luckyNumbers.insertAtStart(10);
            luckyNumbers.printAllNodes();
            luckyNumbers.insertAtPosition(20, 1);
            luckyNumbers.printAllNodes();
            luckyNumbers.insertAtPosition(30,3);
            luckyNumbers.printAllNodes();
            luckyNumbers.insertAtPosition(50,5);
            luckyNumbers.printAllNodes();
            luckyNumbers.insertAtPosition(15,3);
            luckyNumbers.printAllNodes();
            luckyNumbers.deleteAtStart();
            luckyNumbers.printAllNodes();

           luckyNumbers.createloop();
           
          System.out.println("\nis loop present "+luckyNumbers.isLoopPresent());
          //   System.out.println("\nmiddle number in list : "+luckyNumbers.returnMiddleNOde());
          


            




    }

    public static void test1()
    {
            singlyLinkedList singlyList = new singlyLinkedList();
            singlyLinkedList luckyNumbers = new singlyLinkedList();
           
            singlyList.printAllNodes();

            singlyList.insertAtStart(100);
            singlyList.printAllNodes();

            singlyList.insertAtStart(101);
            singlyList.printAllNodes();

            luckyNumbers.insertAtStart(10);
            luckyNumbers.printAllNodes();

            singlyList.insertAtStart(102);
            singlyList.printAllNodes();
            
            luckyNumbers.insertAtStart(20);
            luckyNumbers.printAllNodes();

            luckyNumbers.insertAtEnd(1);
            luckyNumbers.printAllNodes();

            singlyList.insertAtEnd(500);
            singlyList.printAllNodes();

            luckyNumbers.insertAtStart(30);
            luckyNumbers.insertAtStart(40);
            luckyNumbers.printAllNodes();
            luckyNumbers.insertAtPosition(555, 0);
            luckyNumbers.insertAtPosition(555, 100);
            
            luckyNumbers.insertAtPosition(1000,3);
            luckyNumbers.printAllNodes();
    }
}
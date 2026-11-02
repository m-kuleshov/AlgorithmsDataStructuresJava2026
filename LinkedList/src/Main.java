public class Main {

  public static void printList(ListNode head) {
    System.out.print("[");
    for (ListNode node = head; node != null; node = node.next) {
      System.out.print(node.val + (node.next != null ? "," : ""));
    }
    System.out.println("]");
  }

  public static void main(String[] args) {
    Solution solution = new Solution();

    ListNode list1 = new ListNode(1, new ListNode(2, new ListNode(4)));
    ListNode list2 = new ListNode(1, new ListNode(2, new ListNode(3)));
    ListNode mergedList1 = solution.mergeTwoLists(list1, list2);
    printList(mergedList1);

    ListNode mergedList2 = solution.mergeTwoLists(null, null);
    printList(mergedList2);

    ListNode list3 = new ListNode(0);
    ListNode mergedList3 = solution.mergeTwoLists(null, list3);
    printList(mergedList3);
  }
}
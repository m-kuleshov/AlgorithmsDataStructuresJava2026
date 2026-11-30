import java.util.Collections;
import java.util.LinkedList;

public class Main {

  public static void printList(ListNode head) {
    System.out.print("[");
    for (ListNode node = head; node != null; node = node.next) {
      System.out.print(node.val + (node.next != null ? "," : ""));
    }
    System.out.println("]");
  }

  public static LinkedList<Integer> mergeLinkedLists(LinkedList<Integer> list1,
      LinkedList<Integer> list2) {
    LinkedList<Integer> merged = new LinkedList<>();
    if (list1 != null) {
      merged.addAll(list1);
    }
    if (list2 != null) {
      merged.addAll(list2);
    }
    Collections.sort(merged);
    return merged;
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

    System.out.println(" ");

    LinkedList<Integer> list4 = new LinkedList<>();
    Collections.addAll(list4, 1, 2, 4);

    LinkedList<Integer> list5 = new LinkedList<>();
    Collections.addAll(list5, 1, 2, 3);

    LinkedList<Integer> mergedList4 = mergeLinkedLists(list4, list5);
    System.out.println(mergedList4);

    LinkedList<Integer> mergedList5 = mergeLinkedLists(null, null);
    System.out.println(mergedList5);

    LinkedList<Integer> list6 = new LinkedList<>();
    Collections.addAll(list6, 0);
    LinkedList<Integer> mergedList6 = mergeLinkedLists(null, list6);
    System.out.println(mergedList6);
  }
}
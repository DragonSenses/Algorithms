class Solution {
  public ListNode swapPairs(ListNode head) {

    if (head == null || head.next == null) {
      return head;
    }

    ListNode sentinel = new ListNode(0);
    sentinel.next = head;

    ListNode prev = sentinel;

    return sentinel.next;
  }
}
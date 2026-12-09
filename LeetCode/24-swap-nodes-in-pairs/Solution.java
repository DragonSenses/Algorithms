class Solution {
  public ListNode swapPairs(ListNode head) {

    if (head == null || head.next == null) {
      return head;
    }

    ListNode sentinel = new ListNode(0);
    sentinel.next = head;

    ListNode prev = sentinel;

    while (prev.next != null && prev.next.next != null) {

      ListNode first = prev.next;
      ListNode second = first.next;

      first.next = second.next;
      second.next = first;
      prev.next = second;

      prev = first;

    }

    return sentinel.next;
  }
}
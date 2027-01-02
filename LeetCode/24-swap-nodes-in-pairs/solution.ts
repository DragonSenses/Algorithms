/**
 * Represents a node in a singly linked list.
 */
class ListNode {
  val: number;
  next: ListNode | null;

  constructor(val?: number, next?: ListNode | null) {
    this.val = val ?? 0;
    this.next = next ?? null;
  }
}

function swapPairs(head: ListNode | null): ListNode | null {
  if (head === null || head.next === null) {
    return head;
  }

  const sentinel = new ListNode(0, head);

  let prev: ListNode = sentinel;

  while (prev.next !== null && prev.next.next !== null) {

    const first = prev.next;
    const second = first.next!;

    // Rewire pointers to swap the pair.
    first.next = second.next;
    second.next = first;
    prev.next = second;
  }
};
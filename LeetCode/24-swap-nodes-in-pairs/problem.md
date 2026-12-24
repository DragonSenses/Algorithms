# 24. Swap Nodes in Pairs

<p>Given a&nbsp;linked list, swap every two adjacent nodes and return its head. You must solve the problem without&nbsp;modifying the values in the list's nodes (i.e., only nodes themselves may be changed.)</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">head = [1,2,3,4]</span></p>

<p><strong>Output:</strong> <span class="example-io">[2,1,4,3]</span></p>

<p><strong>Explanation:</strong></p>

<p><img alt="" style="width: 422px; height: 222px;" src="img/24-1.jpg"></p>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">head = []</span></p>

<p><strong>Output:</strong> <span class="example-io">[]</span></p>
</div>

<p><strong class="example">Example 3:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">head = [1]</span></p>

<p><strong>Output:</strong> <span class="example-io">[1]</span></p>
</div>

<p><strong class="example">Example 4:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">head = [1,2,3]</span></p>

<p><strong>Output:</strong> <span class="example-io">[2,1,3]</span></p>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li>The number of nodes in the&nbsp;list&nbsp;is in the range <code>[0, 100]</code>.</li>
	<li><code>0 &lt;= Node.val &lt;= 100</code></li>
</ul>

---

# Solution

- [Iterative Approach](#iterative-approach)

## **Problem Overview: Swap Nodes in Pairs**

Given the head of a singly linked list, swap every two adjacent nodes and return the new head of the list.

**Important:** You may not modify the values stored in the nodes. Only the node connections (`next` pointers) can be changed.

### Example Transformation

Given:

1 -> 2 -> 3 -> 4


Swap each adjacent pair:

(1, 2) (3, 4)


Result:

2 -> 1 -> 4 -> 3


Output:

[2,1,4,3]

### Examples

#### Example 1

Input:

1 -> 2 -> 3 -> 4


Process:

1 <-> 2  becomes  2 -> 1
3 <-> 4  becomes  4 -> 3


Output:

2 -> 1 -> 4 -> 3

#### Example 2

Input:

[]


Output:

[]


An empty list has nothing to swap.

#### Example 3

Input:

1


Output:

1


A single node has no partner to swap with.

#### Example 4

Input:

1 -> 2 -> 3


Swap first pair:

2 -> 1 -> 3


The last node remains unchanged because no adjacent partner exists.

Output:

[2,1,3]

### Key Constraint

The following approach is not allowed:

1 -> 2

becoming

2 -> 1

by swapping the values stored inside the nodes.

# Iterative Approach

## **Intuition**

Since we are not allowed to swap node values, we must physically rearrange the nodes by updating their `next` pointers.

For every adjacent pair of nodes, we want to transform:

`first -> second`

into:

`second -> first`


The challenge is preserving the connections to the rest of the list while performing the swap.

A sentinel node is useful because the first swap changes the head of the list. By placing a sentinel node before the head, every pair can be processed uniformly, including the first pair.

During each iteration, we identify a pair of nodes, swap their connections, and then move to the next pair. If the list contains an odd number of nodes, the final node remains unchanged because it has no adjacent partner to swap with.

## **Algorithm**

1. Create a `sentinel` node that points to the head of the list.
2. Initialize a pointer `prev` to the `sentinel` node.
3. While there are at least two nodes available to swap:
  1. Let `first` be the first node in the current pair.
  2. Let `second` be the second node in the current pair.
  3. Store the node that comes after the pair.
  4. Update pointers so that:
    * second points to `first`
    * `first` points to the next section of the list
    * `prev` points to second
  5. Move `prev` to `first`, which is now the tail of the swapped pair.
4. Continue until fewer than two nodes remain.
5. Return `sentinel.next` as the new head of the list.

## **Implementation**

### Java

```java
class Solution {
  public ListNode swapPairs(ListNode head) {
    if (head == null || head.next == null) {
      return head;
    }

    // sentinel node simplifies handling swaps involving the head.
    ListNode sentinel = new ListNode(0);
    sentinel.next = head;

    // Points to the node before the current pair.
    ListNode prev = sentinel;

    // Continue while a complete pair exists.
    while (prev.next != null && prev.next.next != null) {

      ListNode first = prev.next;
      ListNode second = first.next;

      // Rewire pointers to swap the pair.
      first.next = second.next;
      second.next = first;
      prev.next = second;

      // Move to the next pair.
      prev = first;
    }

    return sentinel.next;
  }
}
```
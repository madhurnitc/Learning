package com.twentysix;

import java.util.PriorityQueue;

import org.learn.leetcode.medium.ListNode;

public class MergeKSorteeLists {

    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> pq = new PriorityQueue<>((a,b) -> Integer.compare(a.val, b.val));
        for(ListNode list : lists) {
            ListNode head = list;
            pq.offer(head);
        }

        ListNode head = new ListNode();
        ListNode curr = head;
        while(!pq.isEmpty()) {
            ListNode node = pq.poll();
            curr.next = new ListNode(node.val);
            pq.offer(node.next);
            curr = curr.next;
        }

        return head.next;
    }

}

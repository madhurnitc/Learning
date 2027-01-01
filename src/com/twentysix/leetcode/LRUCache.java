package com.twentysix.leetcode;

import java.util.HashMap;
import java.util.Map;

public class LRUCache {

    Map<Integer, Node> map;
    DoubleLinkedList list;
    int capacity;
    
    public LRUCache(int capacity){
        map = new HashMap<>();
        list = new DoubleLinkedList();
        this.capacity = capacity;
    }

    public int get(int key) {
        if(!map.containsKey(key)){
            return -1;
        }
        Node node = map.get(key);
        list.removeNode(node);
        list.addToFront(node);
        return node.value;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            Node node = map.get(key);
            node.value = value;
            list.removeNode(node);
            list.addToFront(node);
            return ;
        }
        if(map.size() == capacity) {
            Node lruNode = list.removeTail();
            map.remove(lruNode.key);
        }
        Node node = new Node(key, value);
        map.put(key, node);
        list.addToFront(node);
    }

    public class Node {
        int key;
        int value;
        Node prev;
        Node next;
        public Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    public class DoubleLinkedList {
        Node head;
        Node tail;

        public DoubleLinkedList() {
            head = new Node(0, 0);
            tail = new Node(0, 0);
            head.next = tail;
            tail.prev = head;
        }

        public void addToFront(Node node){
            node.next = head.next;
            node.prev = head;
            head.next.prev = node;
            head.next = node;
        }

        public void removeNode(Node node){
            node.prev.next = node.next;
            node.next.prev = node.prev;
        }

        public Node removeTail() {
            Node node = tail.prev;
            removeNode(node);
            return node;
        }
    }


    public static void main(String[] args) {
        LRUCache lruCache = new LRUCache(2);
        lruCache.put(2,1);
        lruCache.put(1,1);
        lruCache.put(2,3);
        lruCache.put(4,1);
        System.out.println(lruCache.get(1));;
        System.out.println(lruCache.get(2));
    }

}

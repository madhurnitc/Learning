package com.twentysix.leetcode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import org.learn.leetcode.easy.TreeNode;

public class ZigZagTraversal {

    public List<List<Integer>> zig_zag(TreeNode root) {
        // Your code goes here

        if(root == null) {
            return new ArrayList<>();
        }

        Queue<TreeNode> queue = new LinkedList<>();
        List<List<Integer>> result = new ArrayList<>();
        queue.offer(root);
        boolean leftToRight = true;
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> levelResult = new LinkedList<>();
            for(int i =0; i<levelSize; i++){
                TreeNode node = queue.poll();
                if(leftToRight) {
                    levelResult.addLast(node.val);
                }else {
                    levelResult.addFirst(node.val);
                }
                levelResult.add(node.val);
                if(node.left != null) {
                    queue.offer(node.left);
                }
                if(node.right != null) {
                    queue.offer(node.right);
                }
                
            }
            leftToRight = !leftToRight;
            
        }
        return  result;
    }

}

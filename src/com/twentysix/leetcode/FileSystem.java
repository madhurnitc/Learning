package com.twentysix.leetcode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

class FileSystem {

    TrieFSNode root;

    public FileSystem() {
        root = new TrieFSNode();
    }
    
    private TrieFSNode walk(String path) {
        TrieFSNode curr = root;
        for (String dir : path.split("/")) {
            if (dir.isEmpty()) continue;
            curr = curr.children.computeIfAbsent(dir, d -> new TrieFSNode());
        }
        return curr;
    }
    public List<String> ls(String path) {
        TrieFSNode node = walk(path);
         if (node.isFile) {
            
            return List.of(path.substring(path.lastIndexOf('/') + 1));
        }
        return new ArrayList<>(node.children.keySet());
    }
    
    public void mkdir(String path) {
        TrieFSNode currNode = walk(path);
    }
    
    public void addContentToFile(String filePath, String content) {
        TrieFSNode currNode = walk(filePath);
        currNode.sb.append(content);
        currNode.isFile = true;
    }
    
    public String readContentFromFile(String filePath) {
        
        TrieFSNode currNode = walk(filePath);
        return currNode.sb.toString();
    }

    public class TrieFSNode {
        Map<String, TrieFSNode> children;
        StringBuilder sb ;
        boolean isFile;

        public  TrieFSNode() {
            children = new  TreeMap<>();
            sb = new StringBuilder();
        }
    }

    public static void main(String[] args) {
        FileSystem fs = new FileSystem();
        fs.ls("/");
        fs.mkdir("/a/b/c");
        fs.addContentToFile("/a/b/c/d", "hello");
        fs.ls("/");
        System.out.println(fs.readContentFromFile("/a/b/c/d"));;
    }
}

/**
 * Your FileSystem object will be instantiated and called as such:
 * FileSystem obj = new FileSystem();
 * List<String> param_1 = obj.ls(path);
 * obj.mkdir(path);
 * obj.addContentToFile(filePath,content);
 * String param_4 = obj.readContentFromFile(filePath);
 */
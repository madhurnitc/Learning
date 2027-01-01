package com.twentysix.leetcode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class GraphValidTree {

    public boolean validTree(int n, int[][] edges) {

        Map<Integer, List<Integer>> adjList = new HashMap<>();
        Set<Integer> seen = new HashSet<>();
        if(edges.length != n-1) {
            return false;
        }
        for(int[] edge : edges) {
            adjList.getOrDefault(edge[0], new ArrayList<>()).add(edge[1]);
            adjList.getOrDefault(edge[1], new ArrayList<>()).add(edge[0]);
        }

        if(!isAcyclic(adjList, seen, 0, -1)) {
            return false;
        }

        return seen.size() == n;

    }

    private boolean isAcyclic(Map<Integer, List<Integer>> adjList, Set<Integer> seen, int node, int parent){
        if(seen.contains(node)) {
            return false;
        }
        seen.add(node);
        for(Integer neighbor : adjList.get(node)){
            if(neighbor != parent) {
                boolean acyclic = isAcyclic(adjList, seen, neighbor, node);
                if(!acyclic){
                    return false;
                }
            }
        }

        return true;
    }

}

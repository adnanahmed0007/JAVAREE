package Graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.*;

public class g1 {
    private HashMap<String, ArrayList<String>> adjlist = new HashMap<>();
    private HashMap<String, Boolean> visited = new HashMap<>();

    public boolean addvertex(String vertex) {
        if (adjlist.get(vertex) == null) {
            adjlist.put(vertex, new ArrayList<>());
            visited.put(vertex, false);
            return true;

        }
        return false;

    }

    public boolean addedge(String vertex, String vertex1) {
        if (adjlist.get(vertex) != null && adjlist.get(vertex1) != null) {
            adjlist.get(vertex).add(vertex1);
            adjlist.get(vertex1).add(vertex);
            return true;
        }
        return false;

    }

    public boolean remove(String vertex, String vertex1) {
        if (adjlist.get(vertex) != null && adjlist.get(vertex1) != null) {
            adjlist.get(vertex).remove(vertex1);
            adjlist.get(vertex1).remove(vertex);
            return true;

        }
        return false;
    }

    public void dfs(String vertex) {
        visited.put(vertex, true);
        System.out.println(vertex);
        for (String neighbour : adjlist.get(vertex)) {
            if (!visited.get(neighbour)) {
                dfs(neighbour);
            }
        }
    }

    public void print() {
        System.out.println(adjlist);
    }
}

class maubww {
    public static void main(String[] args) {
        g1 hy = new g1();
        hy.addvertex("A");
        hy.addvertex("B");
        hy.addvertex("C");
        hy.addedge("A", "B");
        hy.addedge("A", "C");
        hy.addedge("C", "B");
        hy.dfs("A");

    }
}
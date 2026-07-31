package Graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.*;

class g2 {
    private HashMap<String, ArrayList<String>> adj = new HashMap<>();
    private HashMap<String, Boolean> visited = new HashMap<>();

    public boolean addvertex(String vertex) {
        if (adj.get(vertex) == null) {
            ArrayList<String> list = new ArrayList<>();
            adj.put(vertex, list);
            visited.put(vertex, false);
            return true;

        }
        return false;

    }

    public boolean addedge(String vertex, String vertex1) {
        if (adj.get(vertex) != null && adj.get(vertex1) != null) {
            adj.get(vertex).add(vertex1);
            adj.get(vertex1).add(vertex);

            return true;

        }
        return false;
    }

    public boolean remove(String vertex, String vertex1) {
        if (adj.get(vertex) != null && adj.get(vertex1) != null) {
            adj.get(vertex).remove(vertex1);
            adj.get(vertex1).remove(vertex);
            return true;

        }
        return false;
    }

    public void dfs(String vertex) {
        visited.put(vertex, true);
        System.out.println(vertex);
        for (String neighbour : adj.get(vertex)) {
            if (!visited.get(neighbour)) {
                dfs(neighbour);

            }

        }

    }

    public void print() {
        System.out.println(adj);
    }

}

class ma11ubww {
    public static void main(String[] args) {
        g2 hy = new g2();
        hy.addvertex("A");
        hy.addvertex("B");
        hy.addvertex("C");
        hy.addvertex("D");

        hy.addedge("A", "B");
        hy.addedge("A", "C");
        hy.addedge("B", "D");
        hy.dfs("A");

    }
}
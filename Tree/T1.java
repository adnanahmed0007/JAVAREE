package Tree;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import javax.swing.tree.TreeNode;

public class T1 {
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int value) {
            this.data = value;
            this.left = null;
            this.right = null;
        }
    }

    public Node insert(Node root, int value) {
        if (root == null) {
            return new Node(value);

        }
        if (value < root.data) {
            root.left = insert(root.left, value);

        } else if (value > root.data) {
            root.right = insert(root.right, value);
        }
        return root;
    }

    public void inorder(Node root) {
        if (root == null) {
            return;

        }
        inorder(root.left);
        System.out.println(root.data);
        inorder(root.right);
    }

    public void postoerder(Node root) {
        if (root == null) {
            return;
        }
        postoerder(root.left);
        postoerder(root.right);
        System.out.println(root.data);

    }

    public void preoerde(Node root) {
        if (root == null) {
            return;
        }
        System.out.println(root.data);
        preoerde(root.left);
        preoerde(root.right);
    }

    public int lonestpath(Node root) {
        if (root == null) {
            return 0;
        }
        int k = 1 + lonestpath(root.left);
        int k1 = 1 + lonestpath(root.right);
        int max = Math.max(k, k1);
        return max;

    }

    public boolean isSameTree(Node p, Node q) {
        if (q == null && p == null) {
            return true;
        }
        if (q == null && p != null) {
            return false;
        }
        if (q != null && p == null) {
            return false;
        }
        if (p.data != q.data) {
            return false;
        }
        boolean k = isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
        return k;

    }

    public Node invert(Node root) {
        if (root == null) {
            return root;
        }
        Node temp = root.left;
        root.left = root.right;
        root.right = temp;
        invert(root.left);
        invert(root.right);
        return root;
    }

    public boolean mirror(Node left, Node right) {
        if (left == null && right == null) {
            return true;
        }
        if (left != null && right == null) {
            return false;
        }
        if (left == null && right != null) {
            return false;
        }
        if (left.data != right.data) {
            return false;
        }
        boolean k = mirror(left.left, right.right) && mirror(left.right, right.left);
        return k;

    }

    public boolean syem(Node root) {
        if (root == null) {
            return true;
        }
        boolean k = mirror(root.left, root.right);
        return k;

    }

    public boolean Subtree(Node root, Node subroot) {
        boolean k = false;

        if (root == null && subroot != null) {
            return false;
        }

        if (root != null && subroot == null) {
            return false;
        }
        if (root == null && subroot == null) {
            return true;
        }

        if (root.data == subroot.data) {
            k = isSameTree(root, subroot);

        }
        boolean k1 = Subtree(root.left, subroot);
        boolean k2 = Subtree(root.right, subroot);

        return k || k1 || k2;

    }

    public boolean isBalanced(Node root) {
        if (root == null) {
            return true;
        }

        int h = maximumdepth(root.left);
        int h1 = maximumdepth(root.right);
        int k = Math.abs(h - h1);
        if (k <= 1) {
            boolean s = true;
            return isBalanced(root.left) && isBalanced(root.right) && s;

        } else {
            return false;
        }

    }

    public int totalNode1(Node root) {
        if (root == null) {
            return 0;
        }
        int k = 1 + totalNode1(root.left) + totalNode1(root.right);
        return k;

    }

    public int countLeft(Node root) {
        if (root == null) {
            return 0;
        }
        int k = 1 + countLeft(root.left);
        return k;
    }

    public int countRight(Node root) {
        if (root == null) {
            return 0;
        }
        int k = 1 + countRight(root.right);
        return k;

    }

    public int totalNode(Node root) {
        if (root == null) {
            return 0;
        }
        int first = countLeft(root);
        int second = countRight(root);
        if (first == second) {

            int s = (int) Math.pow(2, first);
            return s - 1;
        } else {
            int k = 1 + totalNode(root.right) + totalNode(root.left);
            return k;
        }

    }

    public int maximumdepth(Node root) {
        if (root == null) {
            return 0;
        }
        int k1 = 1 + maximumdepth(root.left);
        int k = 1 + maximumdepth(root.right);
        return Math.max(k, k1);
    }

    public int diameter(Node root) {
        if (root == null) {
            return 0;
        }
        int leftHeight = maximumdepth(root.left);
        int rightHeight = maximumdepth(root.right);
        int diameter = rightHeight + leftHeight;
        int k = diameter(root.left);
        int s1 = diameter(root.right);
        if (diameter > k && diameter > s1) {
            return diameter;
        } else if (k > diameter && k > s1) {
            return k;
        } else {
            return s1;
        }

    }

    public List<List<Integer>> levelOrder(Node root) {
        Queue<Node> queue = new LinkedList<>();
        List<List<Integer>> result = new ArrayList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            int k = queue.size();
            List<Integer> list = new ArrayList<>();
            for (int i = 0; i < k; i++) {
                Node current = queue.poll();
                list.add(current.data);

            }
            result.add(list);

        }
        return result;

    }

    public boolean hasPathSum(Node root, int targetSum) {
        if (root == null) {
            return false;
        }
        int rem = targetSum - root.data;
        if (rem == 0 && root.left == null && root.right == null) {
            return true;
        }
        boolean k = hasPathSum(root.left, rem) || hasPathSum(root.right, rem);
        return k;

    }

    public boolean Chcek(Node root, int max, int min) {
        if (root.data > min && root.data < max) {
            int min1 = min;
            int max1 = root.data;

            int min2 = root.data;
            int max2 = max;
            return Chcek(root.left, max1, min1) && Chcek(root.right, max2, min2);
        } else {
            return false;
        }

    }

    public boolean valid(Node root) {
        if (root == null) {
            return true;
        }
        int max = Integer.MAX_VALUE;
        int min = Integer.MIN_VALUE;
        return Chcek(root, max, min);

    }

    public Node lowest(Node root, Node p, Node q) {

        int rv = root.data;
        int pv = p.data;
        int qv = q.data;
        if (pv < rv && qv < rv) {
            Node k = lowest(root.left, p, q);
            return k;
        } else if (pv > rv && qv > rv) {
            Node k = lowest(root.right, p, q);
            return k;
        } else {
            return root;
        }

    }

    public Node take(int nums[], int left, int right) {
        if (right < left) {
            return null;
        }
        int mid = (left + right) / 2;
        Node root = new Node(nums[mid]);
        root.left = take(nums, left, mid - 1);
        root.right = take(nums, mid + 1, right);
        return root;

    }

    public Node Convert(int nums[]) {
        int left = 0;
        int right = nums.length - 1;

        Node k = take(nums, left, right);

        return k;

    }

    int count = 0;

    public int kthSmallest(Node root, int k) {
        if (root == null) {
            return -1;
        }

        int left = kthSmallest(root.left, k);
        if (left != -1) {
            return left;
        }
        count++;
        if (count == k) {
            return root.data;
        }

        return kthSmallest(root.right, k);

    }

    public ArrayList<Integer> node1(Node root, ArrayList<Integer> list1) {
        if (root == null) {
            return list1;
        }
        node1(root.left, list1);
        list1.add(root.data);
        node1(root.right, list1);
        return list1;

    }

    public Node coomon(Node root, Node p, Node q) {
        if (root == null) {
            return null;
        }
        if (root == q) {
            return q;
        }
        if (root == p) {
            return p;

        }
        Node left = coomon(root.left, p, q);
        Node right = coomon(root.right, p, q);
        if (left != null && right != null) {
            return root;
        }
        if (left != null) {
            return left;
        }
        if (right != null) {
            return right;
        }

        return null;
    }

    public void eachlee(Node root) {
        ArrayList<ArrayList<Integer>> list1 = new ArrayList<>();
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            int k = queue.size();
            ArrayList<Integer> list2 = new ArrayList<>();
            for (int i = 0; i < k; i++) {
                Node k1 = queue.poll();
                list2.add(k1.data);
                if (k1.left != null) {
                    queue.add(k1.left);
                }

                if (k1.right != null) {
                    queue.add(k1.right);
                }

            }
            list1.add(list2);
        }
        System.out.println(list1);
        for (int i = 0; i < list1.size(); i++) {
            System.out.println(list1.get(i).get(list1.get(i).size() - 1));
        }
    }

}

class mai1dd {
    public static void main(String[] args) {
        T1 hy = new T1();

        T1.Node root = null;

        root = hy.insert(root, 50);
        root = hy.insert(root, 30);
        root = hy.insert(root, 70);
        root = hy.insert(root, 20);
        root = hy.insert(root, 40);
        root = hy.insert(root, 60);
        root = hy.insert(root, 80);
        hy.eachlee(root);
    }
}
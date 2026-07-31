package AW;

public class m6 {
    class Node {
        int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }
    }

    public Node insert(Node root, int value) {
        if (root == null) {
            return new Node(value);
        } else if (value < root.value) {
            root.left = insert(root.left, value);
        } else {
            root.right = insert(root.right, value);
        }
        return root;
    }

    public void inorder(Node root) {
        if (root == null) {
            return;
        }
        inorder(root.left);
        System.out.println(root.value);
        inorder(root.right);
    }

    public void preorder(Node root) {
        if (root == null) {
            return;
        }
        System.out.println(root.value);
        preorder(root.left);
        preorder(root.right);
    }

    public void postOrder(Node root) {
        if (root == null) {
            return;
        }

        postOrder(root.left);
        postOrder(root.right);
        System.out.println(root.value);
    }

    public boolean same(Node p, Node q) {
        if (p == null && q == null) {
            return true;

        } else if (p == null || q == null) {
            return false;

        } else if (p.value != q.value) {
            return false;

        }
        return same(p.left, q.left) && same(p.right, q.right);

    }

    int max = Integer.MIN_VALUE;

    public int maximumSubtree(Node q) {
        if (q == null) {
            return 0;
        }
        int k = maximumSubtree(q.right);
        int k1 = maximumSubtree(q.left);
        int diameter = k + k1;
        max = Math.max(diameter, max);
        return 1 + Math.max(k, k1);

    }
    public int check(Node q,int sum){
        if(q.value==0)
        {
            return ;
        }
        int k=check(q.left, sum)
    }

}

class maibsdrSs {

    public static void main(String[] args) {

        m6 tree = new m6();

        m6.Node root = null;

        root = tree.insert(root, 10);
        root = tree.insert(root, 5);
        root = tree.insert(root, 15);
        root = tree.insert(root, 3);
        root = tree.insert(root, 7);
        tree.inorder(root);

    }
}
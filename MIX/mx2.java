package MIX;

public class mx2 {
    Node head;
    Node tail;
    Node head1;

    int length;

    class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
        }

    }

    public void AddNode(int value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
            tail = newNode;

        } else {
            tail.next = newNode;
            tail = newNode;
        }
    }

    public void revrse() {
        Node temp = null;
        Node temp1 = head;
        while (temp1 != null) {
            Node neXtNode = temp1.next;
            temp1.next = temp;
            temp = temp1;
            temp1 = neXtNode;
        }
        head = temp;
    }

    public void millde() {
        Node fast = head;
        Node slow = head;
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }
        System.out.println(slow.value);
    }

    public void detectloop() {
        Node fast = head;
        Node slow = head;
        while (fast != null && fast.next != null) {

            fast = fast.next.next;
            slow = slow.next;
            if (fast == slow) {
                System.out.println("loop dtetecd");
                break;
            }
        }
    }

    public void loopfind() {
        Node fast = head;
        Node slow = head;
        while (fast != null && fast.next != null) {

            fast = fast.next.next;
            slow = slow.next;
            if (fast == slow) {
                Node start = head;
                Node DETC = slow;
                while (start != DETC) {
                    start = start.next;
                    DETC = DETC.next;
                }
                System.out.println("we got thev tsrating oint" + " " + start.v);

            }
        }
    }

    public void sorted() {
        Node temp = head;
        Node temp1 = head1;
        Node dummy = new Node(0);
        Node newNode = dummy;
        while (temp != null && temp1 != null) {
            if (temp.value >= temp1.value) {
                newNode.next = temp1;
                newNode = newNode.next;
                temp1 = temp1.next;
            } else if (temp1.value > temp.value) {
                newNode.next = temp;
                newNode = newNode.next;
                temp = temp.next;
            }

        }
        while (temp != null) {
            newNode.next = temp;
            newNode = newNode.next;
            temp = temp.next;
        }
        while (temp1 != null) {
            newNode.next = temp1;
            newNode = newNode.next;
            temp1 = temp1.next;
        }

    }

    public void deletdNode(int n) {
        if (head == null) {
            System.out.println("nothing to dlete");
            return;
        }
        Node dummy = new Node(0);
        dummy.next = head;

        Node fast = dummy;
        Node slow = dummy;
        for (int i = 0; i <= n; i++) {
            if (fast == null) {
                System.out.println("n is greater than te length");
                return;
            }
            fast = fast.next;
        }

        while (fast != null) {
            fast = fast.next;

            slow = slow.next;

        }
        slow.next = slow.next.next;
        head = dummy.next;

    }

    public void plaindrome() {
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        Node k1 = head;

        Node k = rrrse(slow);
        while (k != null) {
            if (k1.value != k.value) {
                System.out.println(false);
                return;
            }
            k1 = k1.next;
            k = k.next;
        }
        System.out.println(true);

    }

    public Node rrrse(Node slow) {
        Node temp = slow;
        Node temp1 = null;
        while (temp != null) {
            Node cuu = temp.next;
            temp.next = temp1;
            temp1 = temp;
            temp = cuu;
        }
        slow = temp1;
        return slow;

    }

    public void add2list() {
        Node temp = head;
        Node temp1 = head1;
        Node dummy = new Node(0);
        Node newNode = dummy;
        int carry = 0;
        while (temp != null || temp1 != null) {
            int sum = carry;
            if (temp != null) {
                sum = sum + temp.value;
                temp = temp.next;

            }
            if (temp1 != null) {
                sum = sum + temp1.value;
                temp1 = temp1.next;
            }
            int digit = sum % 10;
            Node add = new Node(digit);
            carry = sum / 10;
            newNode.next = add;
            newNode = newNode.next;

        }
        if (carry > 0) {
            Node add = new Node(carry);
            newNode.next = add;

        }

    }

    public void print() {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.value);
            temp = temp.next;
        }
    }
}

class mai9988nsee {
    public static void main(String[] args) {
        mx2 jkj = new mx2();
        jkj.AddNode(1);
        jkj.AddNode(2);
        jkj.AddNode(2);
        jkj.AddNode(2);
        jkj.AddNode(1);

        jkj.plaindrome();

    }
}

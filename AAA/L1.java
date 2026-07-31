package AAA;

class adnaa {
    Node head;
    Node tail;
    int length;

    class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    public void addd(int value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
            tail = newNode;
            length++;
        } else {
            tail.next = newNode;
            tail = newNode;
            length++;
        }
    }

    public void atend(int value) {
        Node newNode = new Node(value);
        tail.next = newNode;
        tail = newNode;
        length++;
    }

    public void print() {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.value);
            temp = temp.next;
        }
    }

    public void asddne(int value) {
        Node newNode = new Node(value);
        if (tail == null) {

        }
        newNode.next = head;
        head = newNode;
        length++;

    }

    public void dele(int v) {

        if (head == null) {
            return;
        }
        Node prv = head;
        Node curr = head.next;
        if (prv.value == v) {
            head = head.next;

        } else {
            while (curr != null) {

                if (curr.value == v) {
                    prv.next = curr.next;
                    curr.next = null;
                    break;

                }
                prv = curr;
                curr = curr.next;
            }
        }
    }

    public void revrse() {
        Node curr = head;
        Node prv = null;
        while (curr != null) {
            Node next1 = curr.next;
            curr.next = prv;
            prv = curr;
            curr = next1;
        }
        head = prv;
    }

    public void ree() {
        Node curr = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            curr = curr.next;
            fast = fast.next.next;
        }
        System.out.println(curr.value);
    }
}

class mainsss {
    public static void main(String[] args) {
        adnaa a1 = new adnaa();
        a1.addd(1);
        a1.addd(2);
        a1.addd(3);
        a1.addd(4);

        a1.ree();

    }
}
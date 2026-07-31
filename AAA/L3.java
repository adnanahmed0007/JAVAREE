package AAA;

interface A {
    abstract void ad();

}

interface B {
    abstract void adn();

}

class L3 implements A, B {
    private int age;

    public void setNma(int age) {
        if (age > 0) {
            this.age = age;
        }

    }

    public int ger() {
        return age;
    }

    @Override
    public void ad() {
        System.out.println("Method ad()");
    }

    @Override
    public void adn() {
        System.out.println("Method adn()");
    }
}

class maee {
    public static void main(String[] args) {
        L3 hk = new L3();
        hk.setNma(12);
        hk.ger();
        System.out.println(hk.ger());
    }
}
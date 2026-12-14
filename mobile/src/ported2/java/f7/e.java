package f7;

/** AbstractMutableList.kt */
public abstract class e extends java.util.AbstractList implements java.util.List, u7.d {
    public e() {
        super();
    }

    public abstract int a();

    public abstract Object b(int value);

    public final Object remove(int value) {
        return this.b(value);
    }

    public final int size() {
        return this.a();
    }
}

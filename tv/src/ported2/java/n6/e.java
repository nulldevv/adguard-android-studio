package n6;

/** AbstractMutableList.kt */
public abstract class e extends java.util.AbstractList implements java.util.List, C6.d {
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

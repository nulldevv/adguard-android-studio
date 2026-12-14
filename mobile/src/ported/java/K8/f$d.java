package K8;

/** SmartList.java */
public abstract class f$d implements java.util.Iterator {
    public boolean e;

    public f$d() {}

    public f$d(K8.f$a item) {
        this();
    }

    public abstract void a();

    public abstract Object b();

    public final boolean hasNext() {
        boolean flag = this.e;
        return (flag ^ true);
    }

    public final Object next() {
        boolean flag = this.e;
        if (flag) {
            java.util.NoSuchElementException noSuchElementException = new java.util.NoSuchElementException();
            throw noSuchElementException;
        }
        this.e = true;
        this.a();
        return this.b();
    }
}

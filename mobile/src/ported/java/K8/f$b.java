package K8;

/** SmartList.java */
public class f$b implements java.util.Iterator {
    public static final K8.f$b e;

    static {
        K8.f$b item = new K8.f$b();
        e = item;
    }

    public f$b() {}

    public static K8.f$b a() {
        return K8.f$b.e;
    }

    public boolean hasNext() {
        return false;
    }

    public Object next() {
        java.util.NoSuchElementException noSuchElementException = new java.util.NoSuchElementException();
        throw noSuchElementException;
    }

    public void remove() {
        IllegalStateException illegalStateException = new IllegalStateException();
        throw illegalStateException;
    }
}

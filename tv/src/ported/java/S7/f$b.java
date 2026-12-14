package S7;

/** SmartList.java */
public class f$b implements java.util.Iterator {
    public static final S7.f$b e;

    static {
        S7.f$b item = new S7.f$b();
        e = item;
    }

    public f$b() {}

    public static S7.f$b a() {
        return S7.f$b.e;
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

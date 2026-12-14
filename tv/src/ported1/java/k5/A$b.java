package k5;

/** HashType.java */
public final class A$b implements com.google.crypto.tink.shaded.protobuf.A$e {
    public static final com.google.crypto.tink.shaded.protobuf.A$e a;

    static {
        k5.A$b item = new k5.A$b();
        a = item;
    }

    public A$b() {}

    public boolean a(int value) {
        k5.A item = k5.A.forNumber(value);
        if (item == null) {
            return false;
        }
        return true;
    }
}

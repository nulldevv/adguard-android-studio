package o6;

/** HashType.java */
public final class A$b implements com.google.crypto.tink.shaded.protobuf.A$e {
    public static final com.google.crypto.tink.shaded.protobuf.A$e a;

    static {
        o6.A$b item = new o6.A$b();
        a = item;
    }

    public A$b() {}

    public boolean a(int value) {
        o6.A item = o6.A.forNumber(value);
        if (item == null) {
            return false;
        }
        return true;
    }
}

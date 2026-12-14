package k5;

/** OutputPrefixType.java */
public final class O$b implements com.google.crypto.tink.shaded.protobuf.A$e {
    public static final com.google.crypto.tink.shaded.protobuf.A$e a;

    static {
        k5.O$b item = new k5.O$b();
        a = item;
    }

    public O$b() {}

    public boolean a(int value) {
        k5.O item = k5.O.forNumber(value);
        if (item == null) {
            return false;
        }
        return true;
    }
}

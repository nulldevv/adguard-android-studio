package o6;

/** OutputPrefixType.java */
public final class O$b implements com.google.crypto.tink.shaded.protobuf.A$e {
    public static final com.google.crypto.tink.shaded.protobuf.A$e a;

    static {
        o6.O$b item = new o6.O$b();
        a = item;
    }

    public O$b() {}

    public boolean a(int value) {
        o6.O item = o6.O.forNumber(value);
        if (item == null) {
            return false;
        }
        return true;
    }
}

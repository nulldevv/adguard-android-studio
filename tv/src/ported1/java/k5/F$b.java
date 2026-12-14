package k5;

/** KeyStatusType.java */
public final class F$b implements com.google.crypto.tink.shaded.protobuf.A$e {
    public static final com.google.crypto.tink.shaded.protobuf.A$e a;

    static {
        k5.F$b item = new k5.F$b();
        a = item;
    }

    public F$b() {}

    public boolean a(int value) {
        k5.F item = k5.F.forNumber(value);
        if (item == null) {
            return false;
        }
        return true;
    }
}

package o6;

/** KeyStatusType.java */
public final class F$b implements com.google.crypto.tink.shaded.protobuf.A$e {
    public static final com.google.crypto.tink.shaded.protobuf.A$e a;

    static {
        o6.F$b item = new o6.F$b();
        a = item;
    }

    public F$b() {}

    public boolean a(int value) {
        o6.F item = o6.F.forNumber(value);
        if (item == null) {
            return false;
        }
        return true;
    }
}

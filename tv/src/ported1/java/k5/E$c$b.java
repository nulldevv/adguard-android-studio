package k5;

/** KeyData.java */
public final class E$c$b implements com.google.crypto.tink.shaded.protobuf.A$e {
    public static final com.google.crypto.tink.shaded.protobuf.A$e a;

    static {
        k5.E$c$b item = new k5.E$c$b();
        a = item;
    }

    public E$c$b() {}

    public boolean a(int value) {
        k5.E$c item = k5.E$c.forNumber(value);
        if (item == null) {
            return false;
        }
        return true;
    }
}

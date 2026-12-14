package o6;

/** KeyData.java */
public final class E$c$b implements com.google.crypto.tink.shaded.protobuf.A$e {
    public static final com.google.crypto.tink.shaded.protobuf.A$e a;

    static {
        o6.E$c$b item = new o6.E$c$b();
        a = item;
    }

    public E$c$b() {}

    public boolean a(int value) {
        o6.E$c item = o6.E$c.forNumber(value);
        if (item == null) {
            return false;
        }
        return true;
    }
}

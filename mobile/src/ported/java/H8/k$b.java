package H8;

/** modifierChecks.kt */
public final class k$b extends H8.k {
    public static final H8.k$b b;

    static {
        H8.k$b item = new H8.k$b();
        b = item;
    }

    public k$b() {
        super("must be a member or an extension function", (kotlin.jvm.internal.h) null);
    }

    public boolean b(J7.y functionDescriptor) {
        kotlin.jvm.internal.p.g((Object) functionDescriptor, "functionDescriptor");
        J7.Y item = ((J7.a) functionDescriptor).Z();
        if (item != null) {
            return true;
        }
        J7.Y item2 = ((J7.a) functionDescriptor).e0();
        if (item2 == null) {
            return false;
        }
        return true;
    }
}

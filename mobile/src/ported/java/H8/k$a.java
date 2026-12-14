package H8;

/** modifierChecks.kt */
public final class k$a extends H8.k {
    public static final H8.k$a b;

    static {
        H8.k$a item = new H8.k$a();
        b = item;
    }

    public k$a() {
        super("must be a member function", (kotlin.jvm.internal.h) null);
    }

    public boolean b(J7.y functionDescriptor) {
        kotlin.jvm.internal.p.g((Object) functionDescriptor, "functionDescriptor");
        J7.Y item = ((J7.a) functionDescriptor).Z();
        if (item == null) {
            return false;
        }
        return true;
    }
}

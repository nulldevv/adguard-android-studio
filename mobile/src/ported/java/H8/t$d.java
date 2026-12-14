package H8;

/** modifierChecks.kt */
public final class t$d extends H8.t {
    public static final H8.t$d b;

    static {
        H8.t$d item = new H8.t$d();
        b = item;
    }

    public t$d() {
        super("must have a single value parameter", (kotlin.jvm.internal.h) null);
    }

    public boolean b(J7.y functionDescriptor) {
        kotlin.jvm.internal.p.g((Object) functionDescriptor, "functionDescriptor");
        java.util.List list = ((J7.a) functionDescriptor).i();
        int value = list.size();
        if (value != 1) {
            return false;
        }
        return true;
    }
}

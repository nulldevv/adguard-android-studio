package P7;

/** modifierChecks.kt */
public final class t$d extends P7.t {
    public static final P7.t$d b;

    static {
        P7.t$d item = new P7.t$d();
        b = item;
    }

    public t$d() {
        super("must have a single value parameter", (kotlin.jvm.internal.h) null);
    }

    public boolean a(R6.y functionDescriptor) {
        kotlin.jvm.internal.p.f((Object) functionDescriptor, "functionDescriptor");
        java.util.List list = ((R6.a) functionDescriptor).i();
        int value = list.size();
        if (value != 1) {
            return false;
        }
        return true;
    }
}

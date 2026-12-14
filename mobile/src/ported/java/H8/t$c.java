package H8;

/** modifierChecks.kt */
public final class t$c extends H8.t {
    public static final H8.t$c b;

    static {
        H8.t$c item = new H8.t$c();
        b = item;
    }

    public t$c() {
        super("must have no value parameters", (kotlin.jvm.internal.h) null);
    }

    public boolean b(J7.y functionDescriptor) {
        kotlin.jvm.internal.p.g((Object) functionDescriptor, "functionDescriptor");
        java.util.List list = ((J7.a) functionDescriptor).i();
        return list.isEmpty();
    }
}

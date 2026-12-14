package P7;

/** modifierChecks.kt */
public final class t$c extends P7.t {
    public static final P7.t$c b;

    static {
        P7.t$c item = new P7.t$c();
        b = item;
    }

    public t$c() {
        super("must have no value parameters", (kotlin.jvm.internal.h) null);
    }

    public boolean a(R6.y functionDescriptor) {
        kotlin.jvm.internal.p.f((Object) functionDescriptor, "functionDescriptor");
        java.util.List list = ((R6.a) functionDescriptor).i();
        return list.isEmpty();
    }
}

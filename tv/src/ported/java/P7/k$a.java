package P7;

/** modifierChecks.kt */
public final class k$a extends P7.k {
    public static final P7.k$a b;

    static {
        P7.k$a item = new P7.k$a();
        b = item;
    }

    public k$a() {
        super("must be a member function", (kotlin.jvm.internal.h) null);
    }

    public boolean a(R6.y functionDescriptor) {
        kotlin.jvm.internal.p.f((Object) functionDescriptor, "functionDescriptor");
        R6.Y item = ((R6.a) functionDescriptor).b0();
        if (item == null) {
            return false;
        }
        return true;
    }
}

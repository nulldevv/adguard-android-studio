package P7;

/** modifierChecks.kt */
public final class k$b extends P7.k {
    public static final P7.k$b b;

    static {
        P7.k$b item = new P7.k$b();
        b = item;
    }

    public k$b() {
        super("must be a member or an extension function", (kotlin.jvm.internal.h) null);
    }

    public boolean a(R6.y functionDescriptor) {
        kotlin.jvm.internal.p.f((Object) functionDescriptor, "functionDescriptor");
        R6.Y item = ((R6.a) functionDescriptor).b0();
        if (item != null) {
            return true;
        }
        R6.Y item2 = ((R6.a) functionDescriptor).h0();
        if (item2 == null) {
            return false;
        }
        return true;
    }
}

package S7;

/** specialBuiltinMembers.kt */
public final class H$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final S7.H$c e;

    static {
        S7.H$c item = new S7.H$c();
        e = item;
    }

    public H$c() {
        super(1);
    }

    public final Boolean a(J7.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = G7.h.g0((J7.m) it);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        S7.I$b item = S7.f.m(it);
        if (item == null) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        J7.b item = (J7.b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}

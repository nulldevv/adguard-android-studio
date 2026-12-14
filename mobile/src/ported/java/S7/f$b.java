package S7;

/** specialBuiltinMembers.kt */
public final class f$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final S7.f$b e;

    static {
        S7.f$b item = new S7.f$b();
        e = item;
    }

    public f$b() {
        super(1);
    }

    public final Boolean a(J7.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = it instanceof J7.y;
        if (!flag) {
            return Boolean.valueOf(false);
        }
        S7.f item = S7.f.o;
        boolean flag2 = S7.f.i(item, it);
        if (!flag2) {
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

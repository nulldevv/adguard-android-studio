package S7;

/** specialBuiltinMembers.kt */
public final class f$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final S7.f$a e;

    static {
        S7.f$a item = new S7.f$a();
        e = item;
    }

    public f$a() {
        super(1);
    }

    public final Boolean a(J7.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        S7.f item = S7.f.o;
        boolean flag = S7.f.i(item, it);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        J7.b item = (J7.b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}

package a7;

/** specialBuiltinMembers.kt */
public final class f$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final a7.f$a e;

    static {
        a7.f$a item = new a7.f$a();
        e = item;
    }

    public f$a() {
        super(1);
    }

    public final Boolean a(R6.b it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        a7.f item = a7.f.o;
        boolean flag = a7.f.i(item, it);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        R6.b item = (R6.b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}

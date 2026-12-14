package a7;

/** specialBuiltinMembers.kt */
public final class f$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final a7.f$b e;

    static {
        a7.f$b item = new a7.f$b();
        e = item;
    }

    public f$b() {
        super(1);
    }

    public final Boolean a(R6.b it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        boolean flag = it instanceof R6.y;
        if (!flag) {
            return Boolean.valueOf(false);
        }
        a7.f item = a7.f.o;
        boolean flag2 = a7.f.i(item, it);
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        R6.b item = (R6.b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}

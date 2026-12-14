package a7;

/** specialBuiltinMembers.kt */
public final class H$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final a7.H$c e;

    static {
        a7.H$c item = new a7.H$c();
        e = item;
    }

    public H$c() {
        super(1);
    }

    public final Boolean a(R6.b it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        boolean flag = O6.h.g0((R6.m) it);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        a7.I$b item = a7.f.m(it);
        if (item == null) {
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

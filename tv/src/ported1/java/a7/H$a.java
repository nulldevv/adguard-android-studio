package a7;

/** specialBuiltinMembers.kt */
public final class H$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final a7.H$a e;

    static {
        a7.H$a item = new a7.H$a();
        e = item;
    }

    public H$a() {
        super(1);
    }

    public final Boolean a(R6.b it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        a7.i item = a7.i.a;
        R6.b item2 = y7.c.t(it);
        boolean flag = item.b(item2);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        R6.b item = (R6.b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}

package a7;

/** specialBuiltinMembers.kt */
public final class H$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final a7.H$b e;

    static {
        a7.H$b item = new a7.H$b();
        e = item;
    }

    public H$b() {
        super(1);
    }

    public final Boolean a(R6.b it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        a7.e item = a7.e.o;
        R6.a0 item2 = (R6.a0) it;
        boolean flag = item.j(item2);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        R6.b item = (R6.b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}

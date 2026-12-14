package S7;

/** specialBuiltinMembers.kt */
public final class H$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final S7.H$a e;

    static {
        S7.H$a item = new S7.H$a();
        e = item;
    }

    public H$a() {
        super(1);
    }

    public final Boolean a(J7.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        S7.i item = S7.i.a;
        J7.b item2 = q8.c.t(it);
        boolean flag = item.b(item2);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        J7.b item = (J7.b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}

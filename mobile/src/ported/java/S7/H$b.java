package S7;

/** specialBuiltinMembers.kt */
public final class H$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final S7.H$b e;

    static {
        S7.H$b item = new S7.H$b();
        e = item;
    }

    public H$b() {
        super(1);
    }

    public final Boolean a(J7.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        S7.e item = S7.e.o;
        J7.a0 item2 = (J7.a0) it;
        boolean flag = item.j(item2);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        J7.b item = (J7.b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}

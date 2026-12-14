package S7;

/** specialBuiltinMembers.kt */
public final class e$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final J7.a0 e;

    public e$a(J7.a0 item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(J7.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        S7.I$a item = S7.I.a;
        java.util.Map map = item.j();
        J7.a0 item2 = this.e;
        String text = b8.y.d((J7.a) item2);
        boolean flag = map.containsKey((Object) text);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        J7.b item = (J7.b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}

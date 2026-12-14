package a7;

/** specialBuiltinMembers.kt */
public final class e$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final R6.a0 e;

    public e$a(R6.a0 item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(R6.b it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        a7.I$a item = a7.I.a;
        java.util.Map map = item.j();
        R6.a0 item2 = this.e;
        String text = j7.y.d((R6.a) item2);
        boolean flag = map.containsKey((Object) text);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        R6.b item = (R6.b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}

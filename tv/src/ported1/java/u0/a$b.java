package u0;

/** Adaptation_N91.kt */
public final class a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final u0.a e;

    public a$b(u0.a item) {
        super(1);
        this.e = item;
    }

    public final String a(java.util.List serverList) {
        kotlin.jvm.internal.p.f((Object) serverList, "serverList");
        u0.a item = this.e;
        a3.c item2 = u0.a.d(item);
        u0.a$b$a item3 = new u0.a$b$a(serverList);
        return item2.d((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        String text = this.a(list);
        return text;
    }
}

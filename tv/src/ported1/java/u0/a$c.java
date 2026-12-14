package u0;

/** Adaptation_N91.kt */
public final class a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final u0.a e;

    public a$c(u0.a item) {
        super(1);
        this.e = item;
    }

    public final x1.c a(String json) {
        kotlin.jvm.internal.p.f((Object) json, "json");
        u0.a item = this.e;
        a3.c item2 = u0.a.d(item);
        x1.c$a item3 = x1.c.i;
        x1.b$a item4 = x1.b.n;
        a3.a item5 = item3.a((a3.a) item4);
        Object object = item2.a(json, item5);
        return (x1.c) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        x1.c item = this.a(text);
        return item;
    }
}

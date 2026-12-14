package z0;

/** Adaptation_N91.kt */
public final class a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final z0.a e;

    public a$c(z0.a item) {
        super(1);
        this.e = item;
    }

    public final I1.c a(String json) {
        kotlin.jvm.internal.p.g((Object) json, "json");
        z0.a item = this.e;
        X3.c item2 = z0.a.d(item);
        I1.c$a item3 = I1.c.i;
        I1.b$a item4 = I1.b.n;
        X3.a item5 = item3.a((X3.a) item4);
        Object object = item2.b(json, item5);
        return (I1.c) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        I1.c item = this.a(text);
        return item;
    }
}

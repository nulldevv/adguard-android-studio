package n0;

/** Adaptation_N100.kt */
public final class a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final n0.a e;

    public a$b(n0.a item) {
        super(1);
        this.e = item;
    }

    public final String a(java.util.List cards) {
        kotlin.jvm.internal.p.f((Object) cards, "cards");
        n0.a item = this.e;
        a3.c item2 = n0.a.d(item);
        n0.a$b$a item3 = new n0.a$b$a(cards);
        return item2.d((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        String text = this.a(list);
        return text;
    }
}

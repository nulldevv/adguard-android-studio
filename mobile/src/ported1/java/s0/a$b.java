package s0;

/** Adaptation_N100.kt */
public final class a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final s0.a e;

    public a$b(s0.a item) {
        super(1);
        this.e = item;
    }

    public final String a(java.util.List cards) {
        kotlin.jvm.internal.p.g((Object) cards, "cards");
        s0.a item = this.e;
        X3.c item2 = s0.a.d(item);
        s0.a$b$a item3 = new s0.a$b$a(cards);
        return item2.d((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        String text = this.a(list);
        return text;
    }
}

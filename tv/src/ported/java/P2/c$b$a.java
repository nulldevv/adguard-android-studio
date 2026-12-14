package P2;

/** UpdateManager.kt */
public final class c$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final P2.c$b e;

    public c$b$a(P2.c$b item) {
        super(1);
        this.e = item;
    }

    public final void a(q2.d item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$processData");
        P2.c$b item2 = this.e;
        kotlin.jvm.functions.Function2 function2 = P2.c$b.a(item2);
        P2.c$b$a$a item3 = new P2.c$b$a$a((Object) item);
        P2.c$b$a$b item4 = new P2.c$b$a$b((Object) item);
        function2.invoke((Object) item3, (Object) item4);
    }

    public Object invoke(Object object) {
        q2.d item = (q2.d) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}

package M3;

/** UpdateManager.kt */
public final class c$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final M3.c$b e;

    public c$b$a(M3.c$b item) {
        super(1);
        this.e = item;
    }

    public final void a(n3.d item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$processData");
        M3.c$b item2 = this.e;
        kotlin.jvm.functions.Function2 function2 = M3.c$b.a(item2);
        M3.c$b$a$a item3 = new M3.c$b$a$a((Object) item);
        M3.c$b$a$b item4 = new M3.c$b$a$b((Object) item);
        function2.invoke((Object) item3, (Object) item4);
    }

    public Object invoke(Object object) {
        n3.d item = (n3.d) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}

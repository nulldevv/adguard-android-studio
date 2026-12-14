package z1;

/** FilteringLogEvent_N92_fabac9d7.kt */
public final class a$m extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final z1.a e;

    public a$m(z1.a item) {
        super(1);
        this.e = item;
    }

    public final void a(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        z1.a item = this.e;
        z1.a$a item2 = (z1.a$a) item;
        long value = item2.a();
        Long item3 = Long.valueOf(value);
        view.c("creationTime", item3);
    }

    public Object invoke(Object object) {
        f3.b item = (f3.b) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}

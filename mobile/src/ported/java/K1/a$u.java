package K1;

/** FilteringLogEvent_N92_fabac9d7.kt */
public final class a$u extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final K1.a e;

    public a$u(K1.a item) {
        super(1);
        this.e = item;
    }

    public final void a(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        K1.a item = this.e;
        K1.a$h item2 = (K1.a$h) item;
        long value = item2.a();
        Long item3 = Long.valueOf(value);
        view.f("creationTime", item3);
    }

    public Object invoke(Object object) {
        c4.b item = (c4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}

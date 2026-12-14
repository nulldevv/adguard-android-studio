package o2;

/** GenericRows.kt */
public final class I$h extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final o2.A0 e;

    public I$h(o2.A0 item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(o2.D0 it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        o2.y0 item = it.b();
        o2.A0 item2 = item.e();
        o2.A0 item3 = this.e;
        boolean flag = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        o2.D0 item = (o2.D0) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}

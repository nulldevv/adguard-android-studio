package o2;

/** GenericRows.kt */
public final class I$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final o2.s0 e;

    public I$g(o2.s0 item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(o2.D0 it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        o2.s0 item = it.a();
        o2.s0 item2 = this.e;
        boolean flag = kotlin.jvm.internal.p.b((Object) item, (Object) item2);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        o2.D0 item = (o2.D0) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}

package o2;

/** FragmentSettingHost.kt */
public final class u$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final o2.r0 e;
    public final o2.u i;

    public u$b(o2.r0 item, o2.u item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        o2.r0 item = this.e;
        o2.r0$a item2 = (o2.r0$a) item;
        o2.w0 item3 = item2.a();
        if (item3 == null) {
            o2.r0 item4 = this.e;
            o2.r0$a item5 = (o2.r0$a) item4;
            o2.B0 item6 = item5.c();
            if (item6 == null) {
                return;
            }
            o2.u item7 = this.i;
            item7.f(item6);
            return;
        }
        o2.u item8 = this.i;
        item8.d(item3);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        e7.E item = e7.E.a;
        return item;
    }
}

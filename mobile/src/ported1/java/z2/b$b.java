package z2;

/** SerialSnackHandler.kt */
public final class b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final z2.a e;
    public final z2.b i;

    public b$b(z2.a item, z2.b item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        z2.a item = this.e;
        t7.a item2 = item.h();
        if (item2 == null) {
            if (0 != 0) {
                return;
            }
            z2.b item3 = this.i;
            item3.b();
            return;
        }
        item2.invoke();
        e7.E item4 = e7.E.a;
        if (item4 != null) {
            return;
        }
        z2.b item5 = this.i;
        item5.b();
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        e7.E item = e7.E.a;
        return item;
    }
}

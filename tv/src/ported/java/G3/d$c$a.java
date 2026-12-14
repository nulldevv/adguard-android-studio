package G3;

/** TvDialog.kt */
public final class d$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final long e;
    public final p2.e i;
    public final kotlin.jvm.internal.F j;
    public final androidx.lifecycle.Lifecycle k;
    public final com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.DialogLiquidator l;

    public d$c$a(long value, p2.e item, kotlin.jvm.internal.F item2, androidx.lifecycle.Lifecycle lifecycle, com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.DialogLiquidator dialogLiquidator) {
        super(1);
        this.e = value;
        this.i = item;
        this.j = item2;
        this.k = lifecycle;
        this.l = dialogLiquidator;
    }

    public final void a(H3.a it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        long value = it.a();
        long value2 = this.e;
        int value3 = Long.compare(value, value2);
        if (value3 != 0) {
            return;
        }
        p2.e item = this.i;
        kotlin.jvm.internal.F item2 = this.j;
        Object object = item2.e;
        s2.a item3 = (s2.a) object;
        p2.e$a.a(item, item3, false, 2, (Object) null);
        y2.d item4 = y2.d.a;
        Class type = p2.M.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object2 = item4.f((Object) kClass, (String) null);
        p2.M item5 = (p2.M) object2;
        p2.K item6 = item5.a();
        androidx.lifecycle.Lifecycle lifecycle = this.k;
        com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.DialogLiquidator dialogLiquidator = this.l;
        G3.d$c$a$a item7 = new G3.d$c$a$a(lifecycle, dialogLiquidator);
        p2.L.a(item6, (B6.a) item7);
    }

    public Object invoke(Object object) {
        H3.a item = (H3.a) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}

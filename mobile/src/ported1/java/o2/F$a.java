package o2;

/** GenericRows.kt */
public final class F$a extends kotlin.jvm.internal.r implements t7.o {
    public final o2.z0 e;
    public final o2.y0 i;
    public final o2.s0 j;
    public final o2.B0 k;

    public F$a(o2.z0 item, o2.y0 item2, o2.s0 item3, o2.B0 item4) {
        super(3);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = item4;
    }

    public static void a(o2.z0 item, o2.B0 item2, android.view.View view) {
        o2.F$a.c(item, item2, view);
    }

    public static final void c(o2.z0 item, o2.B0 item2, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) item, "$host");
        kotlin.jvm.internal.p.g((Object) item2, "$route");
        item.f(item2);
    }

    public final void b(N4.e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI view, N4.P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        o2.z0 item3 = this.e;
        o2.y0 item4 = this.i;
        o2.s0 item5 = this.j;
        o2.I.a((android.view.View) view, item3, item4, item5);
        o2.y0 item6 = this.i;
        o2.q0 item7 = o2.o0.a(item6);
        o2.I.b((p5.d) view, item7);
        o2.z0 item8 = this.e;
        o2.B0 item9 = this.k;
        o2.E item10 = new o2.E(item8, item9);
        ((com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) view).setOnClickListener((android.view.View.OnClickListener) item10);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        N4.e0$a item = (N4.e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) object2;
        N4.P$b item2 = (N4.P$b) object3;
        this.b(item, constructITI, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}

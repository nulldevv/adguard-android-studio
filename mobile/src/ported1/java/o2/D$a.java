package o2;

/** GenericRows.kt */
public final class D$a extends kotlin.jvm.internal.r implements t7.o {
    public final o2.z0 e;
    public final o2.y0 i;
    public final o2.s0 j;
    public final o2.t0$b k;
    public final C5.a l;

    public D$a(o2.z0 item, o2.y0 item2, o2.s0 item3, o2.t0$b item4, C5.a item5) {
        super(3);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = item4;
        this.l = item5;
    }

    public static void a(o2.t0$b item, o2.z0 item2, android.view.View view) {
        o2.D$a.c(item, item2, view);
    }

    public static final void c(o2.t0$b item, o2.z0 item2, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) item, "$behavior");
        kotlin.jvm.internal.p.g((Object) item2, "$host");
        o2.t0$c item3 = item.a();
        kotlin.jvm.functions.Function2 function2 = item3.a();
        kotlin.jvm.internal.p.d((Object) view);
        function2.invoke((Object) item2, (Object) view);
    }

    public final void b(N4.e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS view, N4.P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        o2.z0 item3 = this.e;
        o2.y0 item4 = this.i;
        o2.s0 item5 = this.j;
        o2.I.a((android.view.View) view, item3, item4, item5);
        o2.z0 item6 = this.e;
        o2.y0 item7 = this.i;
        o2.A0 item8 = item7.e();
        o2.t0$b item9 = this.k;
        o2.t0$f item10 = item9.b();
        o2.s0 item11 = this.j;
        C5.a item12 = this.l;
        o2.I.c((android.view.View) view, item6, item8, item10, item11, item12);
        o2.y0 item13 = this.i;
        o2.F0 item14 = item13.j();
        o2.I.d((android.view.View) view, item14);
        o2.t0$b item15 = this.k;
        o2.z0 item16 = this.e;
        o2.C item17 = new o2.C(item15, item16);
        ((com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) view).setOnClickListener((android.view.View.OnClickListener) item17);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        N4.e0$a item = (N4.e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS constructITDS = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) object2;
        N4.P$b item2 = (N4.P$b) object3;
        this.b(item, constructITDS, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}

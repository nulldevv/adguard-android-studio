package o2;

/** GenericRows.kt */
public final class B$a extends kotlin.jvm.internal.r implements t7.o {
    public final o2.z0 e;
    public final o2.y0 i;
    public final o2.s0 j;
    public final o2.t0$c k;

    public B$a(o2.z0 item, o2.y0 item2, o2.s0 item3, o2.t0$c item4) {
        super(3);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = item4;
    }

    public static void a(o2.t0$c item, o2.z0 item2, android.view.View view) {
        o2.B$a.c(item, item2, view);
    }

    public static final void c(o2.t0$c item, o2.z0 item2, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) item, "$bodyAction");
        kotlin.jvm.internal.p.g((Object) item2, "$host");
        kotlin.jvm.functions.Function2 function2 = item.a();
        kotlin.jvm.internal.p.d((Object) view);
        function2.invoke((Object) item2, (Object) view);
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
        p2.c item9 = item8.a();
        if (item9 == null) {
            o2.t0$c item10 = this.k;
            o2.z0 item11 = this.e;
            o2.A item12 = new o2.A(item10, item11);
            ((com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) view).setOnClickListener((android.view.View.OnClickListener) item12);
            return;
        }
        o2.b item13 = item9.a();
        if (item13 == null) {
            o2.t0$c item14 = this.k;
            o2.z0 item15 = this.e;
            o2.A item16 = new o2.A(item14, item15);
            ((com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) view).setOnClickListener((android.view.View.OnClickListener) item16);
            return;
        }
        o2.y0 item17 = this.i;
        o2.A0 item18 = item17.e();
        item13.a(item18, (android.view.View) view);
        o2.t0$c item19 = this.k;
        o2.z0 item20 = this.e;
        o2.A item21 = new o2.A(item19, item20);
        ((com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) view).setOnClickListener((android.view.View.OnClickListener) item21);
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

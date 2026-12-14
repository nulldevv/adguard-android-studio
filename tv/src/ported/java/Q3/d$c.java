package Q3;

/** SymbioticActivity.kt */
public final class d$c extends kotlin.jvm.internal.r implements B6.a {
    public final Q3.d e;
    public final y4.c i;

    public d$c(Q3.d item, y4.c item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public static void a(Q3.d item, y4.c item2) {
        Q3.d$c.b(item, item2);
    }

    public static final void b(Q3.d item, y4.c item2) {
        kotlin.jvm.internal.p.f((Object) item, "this$0");
        kotlin.jvm.internal.p.f((Object) item2, "$contextWeakHolder");
        p2.b item3 = Q3.d.r(item);
        Boolean item4 = Boolean.TRUE;
        item3.b((Object) item4);
        Object object = item2.a();
        Q3.d item5 = (Q3.d) object;
        if (item5 == null) {
            return;
        }
        n2.a item6 = n2.a.a;
        boolean flag = item6.h();
        if (!flag) {
            com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$a item7 = com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity.i;
            p2.e item8 = Q3.d.q(item5);
            item7.a((android.app.Activity) item5, item8);
            return;
        }
        ((android.app.Activity) item5).recreate();
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        Q3.d item = this.e;
        y4.c item2 = this.i;
        Q3.e item3 = new Q3.e(item, item2);
        ((android.app.Activity) item).runOnUiThread((Runnable) item3);
    }
}

package T4;

/** SymbioticActivity.kt */
public final class d$c extends kotlin.jvm.internal.r implements t7.a {
    public final T4.d e;
    public final C5.c i;

    public d$c(T4.d item, C5.c item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public static void a(T4.d item, C5.c item2) {
        T4.d$c.b(item, item2);
    }

    public static final void b(T4.d item, C5.c item2) {
        kotlin.jvm.internal.p.g((Object) item, "this$0");
        kotlin.jvm.internal.p.g((Object) item2, "$contextWeakHolder");
        m3.b item3 = T4.d.y(item);
        Boolean item4 = Boolean.TRUE;
        item3.b((Object) item4);
        Object object = item2.a();
        T4.d item5 = (T4.d) object;
        if (item5 == null) {
            return;
        }
        k3.a item6 = k3.a.a;
        boolean flag = item6.h();
        if (!flag) {
            com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$a item7 = com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity.i;
            m3.e item8 = T4.d.x(item5);
            item7.a((android.app.Activity) item5, item8);
            return;
        }
        ((android.app.Activity) item5).recreate();
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        T4.d item = this.e;
        C5.c item2 = this.i;
        T4.e item3 = new T4.e(item, item2);
        ((android.app.Activity) item).runOnUiThread((Runnable) item3);
    }
}

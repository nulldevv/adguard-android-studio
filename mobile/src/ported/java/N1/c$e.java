package N1;

/** BaseSplashActivity.kt */
public final class c$e extends kotlin.jvm.internal.r implements t7.a {
    public final N1.c e;
    public final android.os.Bundle i;

    public c$e(N1.c item, android.os.Bundle bundle) {
        super(0);
        this.e = item;
        this.i = bundle;
    }

    public static void a(N1.c item, U2.b item2, android.os.Bundle bundle) {
        N1.c$e.b(item, item2, bundle);
    }

    public static final void b(N1.c item, U2.b item2, android.os.Bundle bundle) {
        kotlin.jvm.internal.p.g((Object) item, "this$0");
        kotlin.jvm.internal.p.g((Object) item2, "$viewModel");
        if (bundle == null) {
            N1.c.s(item, item2, false);
            return;
        }
        N1.c.s(item, item2, true);
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        N1.c item = this.e;
        U2.b item2 = N1.c.w(item);
        N1.c item3 = this.e;
        android.os.Bundle bundle = this.i;
        N1.d item4 = new N1.d(item3, item2, bundle);
        ((android.app.Activity) item3).runOnUiThread((Runnable) item4);
    }
}

package C1;

/** BaseSplashActivity.kt */
public final class c$e extends kotlin.jvm.internal.r implements B6.a {
    public final C1.c e;
    public final android.os.Bundle i;

    public c$e(C1.c item, android.os.Bundle bundle) {
        super(0);
        this.e = item;
        this.i = bundle;
    }

    public static void a(C1.c item, Z1.b item2, android.os.Bundle bundle) {
        C1.c$e.b(item, item2, bundle);
    }

    public static final void b(C1.c item, Z1.b item2, android.os.Bundle bundle) {
        kotlin.jvm.internal.p.f((Object) item, "this$0");
        kotlin.jvm.internal.p.f((Object) item2, "$viewModel");
        if (bundle == null) {
            C1.c.l(item, item2, false);
            return;
        }
        C1.c.l(item, item2, true);
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        C1.c item = this.e;
        Z1.b item2 = C1.c.p(item);
        C1.c item3 = this.e;
        android.os.Bundle bundle = this.i;
        C1.d item4 = new C1.d(item3, item2, bundle);
        ((android.app.Activity) item3).runOnUiThread((Runnable) item4);
    }
}

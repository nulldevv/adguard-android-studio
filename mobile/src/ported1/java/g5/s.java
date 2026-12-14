package g5;

/** SplashPreDrawListener.kt */
public final class s {
    public final android.view.View a;
    public final m3.b b;

    public s(android.view.View content, m3.b shouldCloseSplashScreenHolder) {
        kotlin.jvm.internal.p.g((Object) content, "content");
        kotlin.jvm.internal.p.g((Object) shouldCloseSplashScreenHolder, "shouldCloseSplashScreenHolder");
        this.a = content;
        this.b = shouldCloseSplashScreenHolder;
    }

    public static final android.view.View a(g5.s item) {
        return item.a;
    }

    public static final m3.b b(g5.s item) {
        return item.b;
    }

    public final void c() {
        android.view.View view = this.a;
        android.view.ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        g5.s$a item = new g5.s$a(this);
        viewTreeObserver.addOnPreDrawListener((android.view.ViewTreeObserver.OnPreDrawListener) item);
    }
}

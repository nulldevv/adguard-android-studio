package c4;

/** SplashPreDrawListener.kt */
public final class i {
    public final android.view.View a;
    public final p2.b b;

    public i(android.view.View content, p2.b shouldCloseSplashScreenHolder) {
        kotlin.jvm.internal.p.f((Object) content, "content");
        kotlin.jvm.internal.p.f((Object) shouldCloseSplashScreenHolder, "shouldCloseSplashScreenHolder");
        this.a = content;
        this.b = shouldCloseSplashScreenHolder;
    }

    public static final android.view.View a(c4.i item) {
        return item.a;
    }

    public static final p2.b b(c4.i item) {
        return item.b;
    }

    public final void c() {
        android.view.View view = this.a;
        android.view.ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        c4.i$a item = new c4.i$a(this);
        viewTreeObserver.addOnPreDrawListener((android.view.ViewTreeObserver.OnPreDrawListener) item);
    }
}

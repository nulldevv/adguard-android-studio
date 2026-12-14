package f2;

/** BrowserHomeFragment.kt */
public final class f$k extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final f2.f e;
    public final String i;

    public f$k(f2.f item, String text) {
        super(1);
        this.e = item;
        this.i = text;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        f2.f item = this.e;
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = ((f2.l) item).I();
        String text = this.i;
        browserViewModel.n1(text);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        e7.E item = e7.E.a;
        return item;
    }
}

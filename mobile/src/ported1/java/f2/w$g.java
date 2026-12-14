package f2;

/** OpenedTabsFragment.kt */
public final class w$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final f2.w e;
    public final String i;

    public w$g(f2.w item, String text) {
        super(1);
        this.e = item;
        this.i = text;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        f2.w item = this.e;
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = f2.w.E(item);
        String text = this.i;
        browserViewModel.o1(text);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        e7.E item = e7.E.a;
        return item;
    }
}

package f2;

/** OpenedTabsFragment.kt */
public final class w$b$a$a extends kotlin.jvm.internal.r implements t7.a {
    public final f2.w e;
    public final String i;

    public w$b$a$a(f2.w item, String text) {
        super(0);
        this.e = item;
        this.i = text;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        f2.w item = this.e;
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = f2.w.E(item);
        String text = this.i;
        browserViewModel.c0(text);
    }
}

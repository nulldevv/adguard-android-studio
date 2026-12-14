package f2;

/** TabFragment.kt */
public final class L$m extends kotlin.jvm.internal.r implements t7.a {
    public final f2.L e;

    public L$m(f2.L item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        f2.L item = this.e;
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = ((f2.l) item).I();
        f2.L item2 = this.e;
        String text = item2.b1();
        f2.L item3 = this.e;
        boolean flag = f2.L.A0(item3);
        browserViewModel.b0(text, flag);
    }
}

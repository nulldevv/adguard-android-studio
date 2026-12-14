package f2;

/** BrowserHomeFragment.kt */
public final class f$d extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.view.ConstructIEII e;
    public final f2.f i;

    public f$d(com.adguard.android.ui.view.ConstructIEII constructIEII, f2.f item) {
        super(0);
        this.e = constructIEII;
        this.i = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.view.ConstructIEII constructIEII = this.e;
        android.text.Editable editable = constructIEII.getText();
        if (editable == null) {
            return;
        }
        String text = editable.toString();
        if (text == null) {
            return;
        }
        com.adguard.android.ui.view.ConstructIEII constructIEII2 = this.e;
        f2.f item = this.i;
        ((android.view.View) constructIEII2).clearFocus();
        com.adguard.mobile.multikit.common.ui.extension.i.f((androidx.fragment.app.Fragment) item);
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = ((f2.l) item).I();
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel.O0(browserViewModel, text, false, 2, (Object) null);
    }
}

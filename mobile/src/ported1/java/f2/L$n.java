package f2;

/** TabFragment.kt */
public final class L$n extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.view.ConstructIEII e;
    public final f2.L i;

    public L$n(com.adguard.android.ui.view.ConstructIEII constructIEII, f2.L item) {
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
        f2.L item = this.i;
        com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText = constructIEII2.getEditTextView();
        if (constructEditText == null) {
            com.adguard.mobile.multikit.common.ui.extension.i.f((androidx.fragment.app.Fragment) item);
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = ((f2.l) item).I();
            String text2 = item.b1();
            browserViewModel.t0(text2, text);
            return;
        }
        ((android.view.View) constructEditText).clearFocus();
        com.adguard.mobile.multikit.common.ui.extension.i.f((androidx.fragment.app.Fragment) item);
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel2 = ((f2.l) item).I();
        String text3 = item.b1();
        browserViewModel2.t0(text3, text);
    }
}

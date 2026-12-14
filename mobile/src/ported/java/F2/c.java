package F2;

/** R8$$SyntheticClass */
public final class c implements android.webkit.ValueCallback {
    public final t7.a a;
    public final t7.a b;

    public c(t7.a item, t7.a item2) {
        this.a = item;
        this.b = item2;
    }

    public final void onReceiveValue(Object object) {
        t7.a item = this.a;
        t7.a item2 = this.b;
        String text = (String) object;
        com.adguard.android.ui.view.BrowserWebView.a(item, item2, text);
    }
}

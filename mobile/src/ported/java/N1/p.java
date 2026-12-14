package N1;

/** R8$$SyntheticClass */
public final class p implements android.webkit.ValueCallback {
    public final android.webkit.CookieManager a;
    public final t7.a b;

    public p(android.webkit.CookieManager cookieManager, t7.a item) {
        this.a = cookieManager;
        this.b = item;
    }

    public final void onReceiveValue(Object object) {
        android.webkit.CookieManager cookieManager = this.a;
        t7.a item = this.b;
        Boolean item2 = (Boolean) object;
        com.adguard.android.ui.activity.PrivateBrowserActivity.J(cookieManager, item, item2);
    }
}

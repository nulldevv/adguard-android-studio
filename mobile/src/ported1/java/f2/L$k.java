package f2;

/** TabFragment.kt */
public final class L$k extends kotlin.jvm.internal.r implements t7.a {
    public final f2.L e;
    public final t7.a i;

    public L$k(f2.L item, t7.a item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        f2.L item = this.e;
        androidx.fragment.app.FragmentActivity fragmentActivity = ((androidx.fragment.app.Fragment) item).getActivity();
        if (fragmentActivity == null) {
            if (0 != 0) {
                return;
            }
            t7.a item2 = this.i;
            item2.invoke();
            e7.E item3 = e7.E.a;
            return;
        }
        f2.L item4 = this.e;
        t7.a item5 = this.i;
        com.adguard.android.ui.view.BrowserWebView browserWebView = f2.L.n0(item4);
        if (browserWebView == null) {
            f2.L$k$a item6 = new f2.L$k$a(item5);
            g2.b.f((g2.a) item4, (android.app.Activity) fragmentActivity, (String) null, (String) null, (String) null, (android.webkit.JsResult) null, (t7.a) item6);
            if (fragmentActivity != null) {
                return;
            }
            t7.a item7 = this.i;
            item7.invoke();
            e7.E item8 = e7.E.a;
            return;
        }
        android.webkit.WebBackForwardList webBackForwardList = ((android.webkit.WebView) browserWebView).copyBackForwardList();
        if (webBackForwardList == null) {
            f2.L$k$a item9 = new f2.L$k$a(item5);
            g2.b.f((g2.a) item4, (android.app.Activity) fragmentActivity, (String) null, (String) null, (String) null, (android.webkit.JsResult) null, (t7.a) item9);
            if (fragmentActivity != null) {
                return;
            }
            t7.a item10 = this.i;
            item10.invoke();
            e7.E item11 = e7.E.a;
            return;
        }
        android.webkit.WebHistoryItem webHistoryItem = webBackForwardList.getCurrentItem();
        if (webHistoryItem == null) {
            f2.L$k$a item12 = new f2.L$k$a(item5);
            g2.b.f((g2.a) item4, (android.app.Activity) fragmentActivity, (String) null, (String) null, (String) null, (android.webkit.JsResult) null, (t7.a) item12);
            if (fragmentActivity != null) {
                return;
            }
            t7.a item13 = this.i;
            item13.invoke();
            e7.E item14 = e7.E.a;
            return;
        }
        String text = webHistoryItem.getUrl();
        f2.L$k$a item15 = new f2.L$k$a(item5);
        g2.b.f((g2.a) item4, (android.app.Activity) fragmentActivity, (String) null, text, (String) null, (android.webkit.JsResult) null, (t7.a) item15);
        if (fragmentActivity != null) {
            return;
        }
        t7.a item16 = this.i;
        item16.invoke();
        e7.E item17 = e7.E.a;
    }
}

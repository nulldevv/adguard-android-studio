package f2;

/** TabFragment.kt */
public final class L$r$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final boolean e;
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS i;
    public final f2.L j;
    public final M4.e k;
    public final String l;

    public L$r$a$a(boolean flag, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS, f2.L item, M4.e item2, String text) {
        super(1);
        this.e = flag;
        this.i = constructITS;
        this.j = item;
        this.k = item2;
        this.l = text;
    }

    public final void a(boolean flag) {
        boolean flag2 = this.e;
        if (flag2) {
            f2.L item = this.j;
            com.adguard.android.ui.view.BrowserWebView browserWebView = f2.L.n0(item);
            if (browserWebView != null) {
                M4.e item2 = this.k;
                item2.e();
                com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS = this.i;
                f2.L item3 = this.j;
                int value = f2.L.r0(item3, flag, false);
                p5.l$a.a((p5.l) constructITS, value, false, 2, (Object) null);
                f2.L item4 = this.j;
                com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = ((f2.l) item4).I();
                String text = this.l;
                browserViewModel.h1(text, (android.webkit.WebView) browserWebView, flag);
                return;
            }
            return;
        }
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS2 = this.i;
        constructITS2.setCheckedQuietly(false);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}

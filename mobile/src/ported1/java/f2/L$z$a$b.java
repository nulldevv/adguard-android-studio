package f2;

/** TabFragment.kt */
public final class L$z$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final f2.L e;
    public final s1.d i;

    public L$z$a$b(f2.L item, s1.d item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final CharSequence a(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "$this$null");
        f2.L item = this.e;
        com.adguard.android.ui.view.BrowserWebView browserWebView = f2.L.n0(item);
        if (browserWebView == null) {
            s1.d item2 = this.i;
            String text = item2.i();
            String text2 = f2.L.q0(item, (String) null, text);
            return text2;
        }
        String text3 = ((android.webkit.WebView) browserWebView).getUrl();
        s1.d item3 = this.i;
        String text4 = item3.i();
        String text5 = f2.L.q0(item, text3, text4);
        return text5;
    }

    public Object invoke(Object object) {
        android.content.Context context = (android.content.Context) object;
        CharSequence charSequence = this.a(context);
        return charSequence;
    }
}

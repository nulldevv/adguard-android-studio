package f2;

/** R8$$SyntheticClass */
public final class z implements android.view.View.OnFocusChangeListener {
    public final com.adguard.android.ui.view.BrowserWebView e;
    public final f2.L i;
    public final com.adguard.android.ui.view.ConstructIEII j;
    public final android.widget.TextView k;
    public final android.widget.ImageView l;
    public final android.widget.ImageView m;
    public final android.widget.ImageView n;

    public z(com.adguard.android.ui.view.BrowserWebView browserWebView, f2.L item, com.adguard.android.ui.view.ConstructIEII constructIEII, android.widget.TextView textView, android.widget.ImageView imageView, android.widget.ImageView imageView2, android.widget.ImageView imageView3) {
        this.e = browserWebView;
        this.i = item;
        this.j = constructIEII;
        this.k = textView;
        this.l = imageView;
        this.m = imageView2;
        this.n = imageView3;
    }

    public final void onFocusChange(android.view.View view, boolean flag) {
        com.adguard.android.ui.view.BrowserWebView browserWebView = this.e;
        f2.L item = this.i;
        com.adguard.android.ui.view.ConstructIEII constructIEII = this.j;
        android.widget.TextView textView = this.k;
        android.widget.ImageView imageView = this.l;
        android.widget.ImageView imageView2 = this.m;
        android.widget.ImageView imageView3 = this.n;
        f2.L.f0(browserWebView, item, constructIEII, textView, imageView, imageView2, imageView3, view, flag);
    }
}

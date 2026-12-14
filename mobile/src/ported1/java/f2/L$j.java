package f2;

/** TabFragment.kt */
public final class L$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final f2.L e;
    public final com.adguard.android.ui.view.BrowserWebView i;
    public final android.widget.ImageView j;
    public final com.google.android.material.progressindicator.LinearProgressIndicator k;
    public final androidx.recyclerview.widget.RecyclerView l;

    public L$j(f2.L item, com.adguard.android.ui.view.BrowserWebView browserWebView, android.widget.ImageView imageView, com.google.android.material.progressindicator.LinearProgressIndicator linearProgressIndicator, androidx.recyclerview.widget.RecyclerView recyclerView) {
        super(1);
        this.e = item;
        this.i = browserWebView;
        this.j = imageView;
        this.k = linearProgressIndicator;
        this.l = recyclerView;
    }

    public final void a(C5.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        Object object = it.a();
        K2.h item = (K2.h) object;
        if (item != null) {
            boolean flag = item instanceof K2.h$a;
            if (!flag) {
                boolean flag2 = item instanceof K2.h$b;
                if (!flag2) {
                    boolean flag3 = item instanceof K2.h$c;
                    if (!flag3) {
                        boolean flag4 = item instanceof K2.h$f;
                        if (!flag4) {
                            boolean flag5 = item instanceof K2.h$e;
                            if (!flag5) {
                                boolean flag6 = item instanceof K2.h$d;
                                if (!flag6) {
                                    return;
                                }
                                f2.L item2 = this.e;
                                com.adguard.android.ui.view.BrowserWebView browserWebView = this.i;
                                K2.h$d item3 = (K2.h$d) item;
                                f2.L.y0(item2, browserWebView, item3);
                                return;
                            }
                            f2.L item4 = this.e;
                            f2.L.C0(item4);
                            return;
                        }
                        f2.L item5 = this.e;
                        androidx.recyclerview.widget.RecyclerView recyclerView = this.l;
                        K2.h$f item6 = (K2.h$f) item;
                        boolean flag7 = item6.e();
                        boolean flag8 = item6.d();
                        f2.L.z0(item5, recyclerView, flag7, flag8, it);
                        return;
                    }
                    f2.L item7 = this.e;
                    com.adguard.android.ui.view.BrowserWebView browserWebView2 = this.i;
                    com.google.android.material.progressindicator.LinearProgressIndicator linearProgressIndicator = this.k;
                    K2.h$c item8 = (K2.h$c) item;
                    f2.L.x0(item7, browserWebView2, linearProgressIndicator, item8);
                    return;
                }
                f2.L item9 = this.e;
                com.adguard.android.ui.view.BrowserWebView browserWebView3 = this.i;
                K2.h$b item10 = (K2.h$b) item;
                f2.L.w0(item9, (android.webkit.WebView) browserWebView3, item10);
                return;
            }
            f2.L item11 = this.e;
            com.adguard.android.ui.view.BrowserWebView browserWebView4 = this.i;
            android.widget.ImageView imageView = this.j;
            K2.h$a item12 = (K2.h$a) item;
            f2.L.v0(item11, browserWebView4, imageView, item12);
            return;
        }
    }

    public Object invoke(Object object) {
        C5.b item = (C5.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}

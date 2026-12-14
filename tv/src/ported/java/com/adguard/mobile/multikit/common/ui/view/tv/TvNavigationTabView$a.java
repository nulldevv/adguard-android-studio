package com.adguard.mobile.multikit.common.ui.view.tv;

/** TvNavigationTabView.kt */
public final class TvNavigationTabView$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView e;
    public final android.widget.TextView i;
    public final android.widget.ImageView j;
    public final int k;

    public TvNavigationTabView$a(com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView tvNavigationTabView, android.widget.TextView textView, android.widget.ImageView imageView, int value) {
        super(2);
        this.e = tvNavigationTabView;
        this.i = textView;
        this.j = imageView;
        this.k = value;
    }

    public final void a(boolean flag, boolean flag2) {
        com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView tvNavigationTabView = this.e;
        android.widget.TextView textView = this.i;
        kotlin.jvm.internal.p.e((Object) textView, "$titleView");
        com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView.b(tvNavigationTabView, textView, flag, flag2);
        com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView tvNavigationTabView2 = this.e;
        android.widget.ImageView imageView = this.j;
        kotlin.jvm.internal.p.e((Object) imageView, "$iconView");
        int value = this.k;
        com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView.a(tvNavigationTabView2, imageView, flag, flag2, value);
    }

    public Object invoke(Object object, Object object2) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        Boolean item2 = (Boolean) object2;
        boolean flag2 = item2.booleanValue();
        this.a(flag, flag2);
        m6.E item3 = m6.E.a;
        return item3;
    }
}

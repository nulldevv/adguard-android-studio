package com.adguard.android.ui.fragment.preferences.filters;
import p1.d;
import e7.E;
import e.f;
import L4.e;
import I2.x$a;

/** FilterDetailsFragment.kt */
public final class FilterDetailsFragment$l extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.widget.ImageView e;
    public final com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment i;
    public final d j;
    public final x$a k;

    public FilterDetailsFragment$l(android.widget.ImageView imageView, com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment filterDetailsFragment, d item, x$a item2) {
        super(1);
        this.e = imageView;
        this.i = filterDetailsFragment;
        this.j = item;
        this.k = item2;
    }

    public final void a(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$popup");
        int value = f.a8;
        android.widget.ImageView imageView = this.e;
        com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment filterDetailsFragment = this.i;
        d item2 = this.j;
        x$a item3 = this.k;
        com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$l$a item4 = new com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$l$a(imageView, filterDetailsFragment, item2, item3);
        item.c(value, (kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}

package com.adguard.android.ui.fragment.preferences.filters;
import t7.a;
import p1.d;
import e7.E;
import e.b;
import L4.c;
import I2.x$a;

/** FilterDetailsFragment.kt */
public final class FilterDetailsFragment$l$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.widget.ImageView e;
    public final com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment i;
    public final d j;
    public final x$a k;

    public FilterDetailsFragment$l$a(android.widget.ImageView imageView, com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment filterDetailsFragment, d item, x$a item2) {
        super(1);
        this.e = imageView;
        this.i = filterDetailsFragment;
        this.j = item;
        this.k = item2;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$item");
        android.widget.ImageView imageView = this.e;
        android.content.Context context = ((android.view.View) imageView).getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        int value = b.G;
        int value2 = y3.c.a(context, value);
        Integer integer = Integer.valueOf(value2);
        item.g(integer);
        com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment filterDetailsFragment = this.i;
        d item2 = this.j;
        x$a item3 = this.k;
        android.widget.ImageView imageView2 = this.e;
        com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$l$a$a item4 = new com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$l$a$a(filterDetailsFragment, item2, item3, imageView2);
        item.f((a) item4);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}

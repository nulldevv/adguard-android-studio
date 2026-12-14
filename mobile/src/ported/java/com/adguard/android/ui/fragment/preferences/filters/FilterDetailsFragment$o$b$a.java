package com.adguard.android.ui.fragment.preferences.filters;
import y4.d$b;
import y4.b;
import i5.d;
import e7.E;
import e.l;
import X1.g;
import I2.x;
import D4.j;
import D4.e;

/** FilterDetailsFragment.kt */
public final class FilterDetailsFragment$o$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment e;
    public final p1.d i;
    public final kotlin.jvm.internal.D j;

    public FilterDetailsFragment$o$b$a(com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment filterDetailsFragment, p1.d item, kotlin.jvm.internal.D item2) {
        super(1);
        this.e = filterDetailsFragment;
        this.i = item;
        this.j = item2;
    }

    public static void a(com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment filterDetailsFragment, p1.d item, kotlin.jvm.internal.D item2, b item3, j item4) {
        com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$o$b$a.c(filterDetailsFragment, item, item2, item3, item4);
    }

    public static final void c(com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment filterDetailsFragment, p1.d item, kotlin.jvm.internal.D item2, b dialog, j item3) {
        kotlin.jvm.internal.p.g((Object) filterDetailsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) item, "$filterWithMeta");
        kotlin.jvm.internal.p.g((Object) item2, "$closeFragment");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item3, "<anonymous parameter 1>");
        x item4 = com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment.K(filterDetailsFragment);
        item4.h(item);
        item2.e = true;
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$negative");
        d item2 = item.d();
        int value = l.L6;
        item2.h(value);
        com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment filterDetailsFragment = this.e;
        p1.d item3 = this.i;
        kotlin.jvm.internal.D item4 = this.j;
        g item5 = new g(filterDetailsFragment, item3, item4);
        item.e((d$b) item5);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}

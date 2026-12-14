package com.adguard.android.ui.fragment.preferences.filters;
import y4.d$c;
import i5.d;
import e7.E;
import e.l;
import C4.f;
import C4.b;
import C4.a;

/** FilterDetailsFragment.kt */
public final class FilterDetailsFragment$o extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment i;
    public final p1.d j;

    public FilterDetailsFragment$o(String text, com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment filterDetailsFragment, p1.d item) {
        super(1);
        this.e = text;
        this.i = filterDetailsFragment;
        this.j = item;
    }

    public static void a(kotlin.jvm.internal.D item, com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment filterDetailsFragment, y4.b item2) {
        com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$o.c(item, filterDetailsFragment, item2);
    }

    public static final void c(kotlin.jvm.internal.D item, com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment filterDetailsFragment, y4.b it) {
        kotlin.jvm.internal.p.g((Object) item, "$closeFragment");
        kotlin.jvm.internal.p.g((Object) filterDetailsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = item.e;
        if (!flag) {
            return;
        }
        com.adguard.mobile.multikit.common.ui.extension.i.h((androidx.fragment.app.Fragment) filterDetailsFragment);
    }

    public final void b(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        kotlin.jvm.internal.D item2 = new kotlin.jvm.internal.D();
        d item3 = ((a) item).v();
        int value = l.N6;
        item3.h(value);
        f item4 = ((a) item).o();
        String text = this.e;
        com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$o$a item5 = new com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$o$a(text);
        item4.i((kotlin.jvm.functions.Function1) item5);
        com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment filterDetailsFragment = this.i;
        p1.d item6 = this.j;
        com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$o$b item7 = new com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$o$b(filterDetailsFragment, item6, item2);
        item.A((kotlin.jvm.functions.Function1) item7);
        com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment filterDetailsFragment2 = this.i;
        X1.f item8 = new X1.f(item2, filterDetailsFragment2);
        ((a) item).w((d$c) item8);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}

package com.adguard.android.ui.fragment.preferences;
import y4.d$b;
import i5.d;
import g5.a;
import e7.E;
import e.l;
import a5.h;
import a5.b;
import W1.z;
import D4.j;
import D4.e;

/** AppDetailsFragment.kt */
public final class AppDetailsFragment$m$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final androidx.fragment.app.FragmentActivity e;
    public final android.view.View i;
    public final kotlin.jvm.internal.G j;

    public AppDetailsFragment$m$b$a(androidx.fragment.app.FragmentActivity fragmentActivity, android.view.View view, kotlin.jvm.internal.G item) {
        super(1);
        this.e = fragmentActivity;
        this.i = view;
        this.j = item;
    }

    public static void a(androidx.fragment.app.FragmentActivity fragmentActivity, android.view.View view, kotlin.jvm.internal.G item, y4.b item2, j item3) {
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment$m$b$a.c(fragmentActivity, view, item, item2, item3);
    }

    public static final void c(androidx.fragment.app.FragmentActivity fragmentActivity, android.view.View view, kotlin.jvm.internal.G item, y4.b dialog, j item2) {
        kotlin.jvm.internal.p.g((Object) fragmentActivity, "$activity");
        kotlin.jvm.internal.p.g((Object) view, "$view");
        kotlin.jvm.internal.p.g((Object) item, "$uiString");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        a item3 = a.a;
        Object object = item.e;
        CharSequence charSequence = (CharSequence) object;
        a.b(item3, (android.content.Context) fragmentActivity, view, charSequence, 0, 8, (Object) null);
        h item4 = new h(view);
        int value = l.Bf;
        ((b) item4).r(value);
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$neutral");
        d item2 = item.d();
        int value = l.Z1;
        item2.h(value);
        androidx.fragment.app.FragmentActivity fragmentActivity = this.e;
        android.view.View view = this.i;
        kotlin.jvm.internal.G item3 = this.j;
        z item4 = new z(fragmentActivity, view, item3);
        item.e((d$b) item4);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}

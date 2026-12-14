package com.adguard.android.ui.fragment.preferences;

/** AppsManagementFragment.kt */
public final class AppsManagementFragment$m$e$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;

    public AppsManagementFragment$m$e$a$a(int value) {
        super(1);
        this.e = value;
    }

    public final void a(android.view.View view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        a5.h item = new a5.h(view);
        int value = this.e;
        a5.b item2 = ((a5.b) item).r(value);
        a5.h item3 = (a5.h) item2;
        ((a5.b) item3).y();
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        e7.E item = e7.E.a;
        return item;
    }
}

package com.adguard.android.ui.fragment.statistics;
import g.h;
import e7.E;
import e.l;
import V2.l$h$d;
import V2.l$h;

/** RecentActivityFragment.kt */
public final class RecentActivityFragment$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final l$h e;
    public final com.adguard.android.ui.fragment.statistics.RecentActivityFragment i;
    public final android.view.View j;

    public RecentActivityFragment$f(l$h item, com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment, android.view.View view) {
        super(1);
        this.e = item;
        this.i = recentActivityFragment;
        this.j = view;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        l$h item = this.e;
        l$h$d item2 = (l$h$d) item;
        android.net.Uri uri = item2.b();
        if (uri == null) {
            return;
        }
        com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment = this.i;
        l$h item3 = this.e;
        android.view.View view = this.j;
        l$h$d item4 = (l$h$d) item3;
        String text = item4.a();
        kotlin.jvm.internal.p.d((Object) view);
        int value = l.zv;
        h.b((androidx.fragment.app.Fragment) recentActivityFragment, text, uri, "", view, value);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        E item = E.a;
        return item;
    }
}

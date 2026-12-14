package com.adguard.android.ui.fragment.statistics;
import t7.a;
import e7.E;
import e.b;
import L4.c;

/** RecentActivityFragment.kt */
public final class RecentActivityFragment$i$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.widget.ImageView e;
    public final com.adguard.android.ui.fragment.statistics.RecentActivityFragment i;
    public final androidx.fragment.app.FragmentActivity j;

    public RecentActivityFragment$i$b(android.widget.ImageView imageView, com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment, androidx.fragment.app.FragmentActivity fragmentActivity) {
        super(1);
        this.e = imageView;
        this.i = recentActivityFragment;
        this.j = fragmentActivity;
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
        com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment = this.i;
        androidx.fragment.app.FragmentActivity fragmentActivity = this.j;
        android.widget.ImageView imageView2 = this.e;
        com.adguard.android.ui.fragment.statistics.RecentActivityFragment$i$b$a item2 = new com.adguard.android.ui.fragment.statistics.RecentActivityFragment$i$b$a(recentActivityFragment, fragmentActivity, imageView2);
        item.f((a) item2);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}

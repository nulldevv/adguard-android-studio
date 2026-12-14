package com.adguard.android.ui.fragment.preferences;

/** PreferencesFragment.kt */
public final class PreferencesFragment$b {
    public final androidx.recyclerview.widget.RecyclerView a;
    public final com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView b;
    public final t7.a c;
    public int d;
    public double e;

    public PreferencesFragment$b(androidx.recyclerview.widget.RecyclerView recyclerView, com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView, t7.a listIsEmpty) {
        kotlin.jvm.internal.p.g((Object) recyclerView, "recyclerView");
        kotlin.jvm.internal.p.g((Object) collapsingView, "collapsingView");
        kotlin.jvm.internal.p.g((Object) listIsEmpty, "listIsEmpty");
        this.a = recyclerView;
        this.b = collapsingView;
        this.c = listIsEmpty;
        this.e = 1.0d;
    }

    public final void a(double value) {
        this.e = value;
        this.c();
    }

    public final void b(int value) {
        this.d = value;
        this.c();
    }

    public final void c() {
        t7.a item = this.c;
        Object object = item.invoke();
        Boolean item2 = (Boolean) object;
        boolean flag = item2.booleanValue();
        if (flag) {
            com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView = this.b;
            int value = ((android.view.View) collapsingView).getHeight();
            if (value <= 0) {
                androidx.recyclerview.widget.RecyclerView recyclerView = this.a;
                int value2 = ((android.view.View) recyclerView).getPaddingBottom();
                androidx.recyclerview.widget.RecyclerView recyclerView2 = this.a;
                int value3 = ((android.view.View) recyclerView2).getPaddingBottom();
                if (value3 == value2) {
                    return;
                }
                androidx.recyclerview.widget.RecyclerView recyclerView3 = this.a;
                ((android.view.View) recyclerView3).setPadding(0, 0, 0, value2);
                return;
            }
            int value4 = this.d;
            com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView2 = this.b;
            int value5 = ((android.view.View) collapsingView2).getHeight();
            double value6 = (double) value5;
            double value7 = this.e;
            double value8 = (1.0d - value7);
            double value9 = (value6 * value8);
            int value10 = (int) value9;
            int value11 = (value4 + value10);
            androidx.recyclerview.widget.RecyclerView recyclerView4 = this.a;
            int value12 = ((android.view.View) recyclerView4).getPaddingBottom();
            if (value12 == value11) {
                return;
            }
            androidx.recyclerview.widget.RecyclerView recyclerView5 = this.a;
            ((android.view.View) recyclerView5).setPadding(0, 0, 0, value11);
            return;
        }
        int value13 = this.d;
        androidx.recyclerview.widget.RecyclerView recyclerView6 = this.a;
        int value14 = ((android.view.View) recyclerView6).getPaddingBottom();
        if (value14 == value13) {
            return;
        }
        androidx.recyclerview.widget.RecyclerView recyclerView7 = this.a;
        ((android.view.View) recyclerView7).setPadding(0, 0, 0, value13);
    }
}

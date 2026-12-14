package com.adguard.android.ui.fragment.low_level;
import t7.o;
import e7.E;
import e.f;
import T1.b;
import N4.e0$a;
import N4.P$b;

/** LowLevelPreferencesBootstrapUpstreamsDetailsFragment.kt */
public final class LowLevelPreferencesBootstrapUpstreamsDetailsFragment$b$a extends kotlin.jvm.internal.r implements o {
    public final int e;
    public final int i;
    public final com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment j;

    public LowLevelPreferencesBootstrapUpstreamsDetailsFragment$b$a(int value, int value2, com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment lowLevelPreferencesBootstrapUpstreamsDetailsFragment) {
        super(3);
        this.e = value;
        this.i = value2;
        this.j = lowLevelPreferencesBootstrapUpstreamsDetailsFragment;
    }

    public static void a(com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment lowLevelPreferencesBootstrapUpstreamsDetailsFragment, android.view.View view) {
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$b$a.c(lowLevelPreferencesBootstrapUpstreamsDetailsFragment, view);
    }

    public static final void c(com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment lowLevelPreferencesBootstrapUpstreamsDetailsFragment, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) lowLevelPreferencesBootstrapUpstreamsDetailsFragment, "this$0");
        com.adguard.mobile.multikit.common.ui.extension.i.h((androidx.fragment.app.Fragment) lowLevelPreferencesBootstrapUpstreamsDetailsFragment);
    }

    public final void b(e0$a item, android.view.View view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$bindViewHolder");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = f.n1;
        android.view.View view2 = view.findViewById(value);
        if (view2 == null) {
            int value2 = f.z9;
            android.view.View view3 = view.findViewById(value2);
            android.widget.TextView textView = (android.widget.TextView) view3;
            if (textView == null) {
                int value3 = f.m9;
                android.view.View view4 = view.findViewById(value3);
                android.widget.TextView textView2 = (android.widget.TextView) view4;
                if (textView2 == null) {
                    return;
                }
                int value4 = this.i;
                textView2.setText(value4);
                return;
            }
            int value5 = this.e;
            textView.setText(value5);
            int value6 = f.m9;
            android.view.View view5 = view.findViewById(value6);
            android.widget.TextView textView3 = (android.widget.TextView) view5;
            if (textView3 == null) {
                return;
            }
            int value7 = this.i;
            textView3.setText(value7);
            return;
        }
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment lowLevelPreferencesBootstrapUpstreamsDetailsFragment = this.j;
        b item3 = new b(lowLevelPreferencesBootstrapUpstreamsDetailsFragment);
        view2.setOnClickListener((android.view.View.OnClickListener) item3);
        int value8 = f.z9;
        android.view.View view6 = view.findViewById(value8);
        android.widget.TextView textView4 = (android.widget.TextView) view6;
        if (textView4 == null) {
            int value9 = f.m9;
            android.view.View view7 = view.findViewById(value9);
            android.widget.TextView textView5 = (android.widget.TextView) view7;
            if (textView5 == null) {
                return;
            }
            int value10 = this.i;
            textView5.setText(value10);
            return;
        }
        int value11 = this.e;
        textView4.setText(value11);
        int value12 = f.m9;
        android.view.View view8 = view.findViewById(value12);
        android.widget.TextView textView6 = (android.widget.TextView) view8;
        if (textView6 == null) {
            return;
        }
        int value13 = this.i;
        textView6.setText(value13);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        e0$a item = (e0$a) object;
        android.view.View view = (android.view.View) object2;
        P$b item2 = (P$b) object3;
        this.b(item, view, item2);
        E item3 = E.a;
        return item3;
    }
}

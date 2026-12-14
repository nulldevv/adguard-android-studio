package com.adguard.android.ui.fragment.preferences.filters;
import t7.o;
import e7.E;
import e.f;
import X4.b;
import X4.a;
import X1.k;
import N4.e0$a;
import N4.P$b;
import I2.z$a;

/** FiltersGroupFragment.kt */
public final class FiltersGroupFragment$d$a extends kotlin.jvm.internal.r implements o {
    public final z$a e;
    public final com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment i;

    public FiltersGroupFragment$d$a(z$a item, com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment) {
        super(3);
        this.e = item;
        this.i = filtersGroupFragment;
    }

    public static void a(com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment, android.view.View view) {
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$d$a.c(filtersGroupFragment, view);
    }

    public static final void c(com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) filtersGroupFragment, "this$0");
        com.adguard.mobile.multikit.common.ui.extension.i.h((androidx.fragment.app.Fragment) filtersGroupFragment);
    }

    public final void b(e0$a item, android.view.View view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = f.V5;
        android.view.View view2 = item.b(value);
        android.widget.ImageView imageView = (android.widget.ImageView) view2;
        if (imageView == null) {
            int value2 = f.z9;
            android.view.View view3 = item.b(value2);
            android.widget.TextView textView = (android.widget.TextView) view3;
            if (textView == null) {
                int value3 = f.m9;
                android.view.View view4 = item.b(value3);
                android.widget.TextView textView2 = (android.widget.TextView) view4;
                if (textView2 == null) {
                    int value4 = f.n1;
                    android.view.View view5 = item.b(value4);
                    if (view5 == null) {
                        return;
                    }
                    com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment = this.i;
                    k item3 = new k(filtersGroupFragment);
                    view5.setOnClickListener((android.view.View.OnClickListener) item3);
                    return;
                }
                z$a item4 = this.e;
                com.adguard.android.model.filter.FilterGroup filterGroup = item4.d();
                int value5 = t2.b.b(filterGroup);
                textView2.setText(value5);
                int value6 = f.n1;
                android.view.View view6 = item.b(value6);
                if (view6 == null) {
                    return;
                }
                com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment2 = this.i;
                k item5 = new k(filtersGroupFragment2);
                view6.setOnClickListener((android.view.View.OnClickListener) item5);
                return;
            }
            z$a item6 = this.e;
            com.adguard.android.model.filter.FilterGroup filterGroup2 = item6.d();
            int value7 = t2.b.c(filterGroup2);
            textView.setText(value7);
            int value8 = f.m9;
            android.view.View view7 = item.b(value8);
            android.widget.TextView textView3 = (android.widget.TextView) view7;
            if (textView3 == null) {
                int value9 = f.n1;
                android.view.View view8 = item.b(value9);
                if (view8 == null) {
                    return;
                }
                com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment3 = this.i;
                k item7 = new k(filtersGroupFragment3);
                view8.setOnClickListener((android.view.View.OnClickListener) item7);
                return;
            }
            z$a item8 = this.e;
            com.adguard.android.model.filter.FilterGroup filterGroup3 = item8.d();
            int value10 = t2.b.b(filterGroup3);
            textView3.setText(value10);
            int value11 = f.n1;
            android.view.View view9 = item.b(value11);
            if (view9 == null) {
                return;
            }
            com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment4 = this.i;
            k item9 = new k(filtersGroupFragment4);
            view9.setOnClickListener((android.view.View.OnClickListener) item9);
            return;
        }
        z$a item10 = this.e;
        com.adguard.android.model.filter.FilterGroup filterGroup4 = item10.d();
        int value12 = t2.b.d(filterGroup4);
        imageView.setImageResource(value12);
        a item11 = item10.c();
        b.g(imageView, item11);
        int value13 = f.z9;
        android.view.View view10 = item.b(value13);
        android.widget.TextView textView4 = (android.widget.TextView) view10;
        if (textView4 == null) {
            int value14 = f.m9;
            android.view.View view11 = item.b(value14);
            android.widget.TextView textView5 = (android.widget.TextView) view11;
            if (textView5 == null) {
                int value15 = f.n1;
                android.view.View view12 = item.b(value15);
                if (view12 == null) {
                    return;
                }
                com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment5 = this.i;
                k item12 = new k(filtersGroupFragment5);
                view12.setOnClickListener((android.view.View.OnClickListener) item12);
                return;
            }
            z$a item13 = this.e;
            com.adguard.android.model.filter.FilterGroup filterGroup5 = item13.d();
            int value16 = t2.b.b(filterGroup5);
            textView5.setText(value16);
            int value17 = f.n1;
            android.view.View view13 = item.b(value17);
            if (view13 == null) {
                return;
            }
            com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment6 = this.i;
            k item14 = new k(filtersGroupFragment6);
            view13.setOnClickListener((android.view.View.OnClickListener) item14);
            return;
        }
        z$a item15 = this.e;
        com.adguard.android.model.filter.FilterGroup filterGroup6 = item15.d();
        int value18 = t2.b.c(filterGroup6);
        textView4.setText(value18);
        int value19 = f.m9;
        android.view.View view14 = item.b(value19);
        android.widget.TextView textView6 = (android.widget.TextView) view14;
        if (textView6 == null) {
            int value20 = f.n1;
            android.view.View view15 = item.b(value20);
            if (view15 == null) {
                return;
            }
            com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment7 = this.i;
            k item16 = new k(filtersGroupFragment7);
            view15.setOnClickListener((android.view.View.OnClickListener) item16);
            return;
        }
        z$a item17 = this.e;
        com.adguard.android.model.filter.FilterGroup filterGroup7 = item17.d();
        int value21 = t2.b.b(filterGroup7);
        textView6.setText(value21);
        int value22 = f.n1;
        android.view.View view16 = item.b(value22);
        if (view16 == null) {
            return;
        }
        com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment filtersGroupFragment8 = this.i;
        k item18 = new k(filtersGroupFragment8);
        view16.setOnClickListener((android.view.View.OnClickListener) item18);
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

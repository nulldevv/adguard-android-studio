package com.adguard.android.ui.fragment.statistics;

/** CompanyStatisticsFragment.kt */
public final class CompanyStatisticsFragment$r extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment e;
    public final android.widget.TextView i;
    public final android.widget.TextView j;
    public final android.widget.ImageView k;
    public final String l;
    public final com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView m;
    public final android.widget.ImageView n;

    public CompanyStatisticsFragment$r(com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment, android.widget.TextView textView, android.widget.TextView textView2, android.widget.ImageView imageView, String text, com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView, android.widget.ImageView imageView2) {
        super(1);
        this.e = companyStatisticsFragment;
        this.i = textView;
        this.j = textView2;
        this.k = imageView;
        this.l = text;
        this.m = collapsingView;
        this.n = imageView2;
    }

    public final void a(C5.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        Object object = it.a();
        V2.f$f item = (V2.f$f) object;
        if (item == null) {
            com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment = this.e;
            N4.Q item2 = com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment.D(companyStatisticsFragment);
            if (item2 == null) {
                Object object2 = it.a();
                V2.f$f item3 = (V2.f$f) object2;
                if (item3 == null) {
                    return;
                }
                t1.c item4 = item3.g();
                if (item4 != null) {
                    android.widget.TextView textView = this.i;
                    String text = item4.c();
                    textView.setText((CharSequence) text);
                    android.widget.TextView textView2 = this.j;
                    String text2 = item4.c();
                    textView2.setText((CharSequence) text2);
                    android.widget.ImageView imageView = this.k;
                    java.lang.ref.WeakReference weakReference = new java.lang.ref.WeakReference((Object) imageView);
                    com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment2 = this.e;
                    V2.f item5 = com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment.E(companyStatisticsFragment2);
                    com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$r$a item6 = new com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$r$a(weakReference);
                    item5.k(item4, (kotlin.jvm.functions.Function1) item6);
                    com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment3 = this.e;
                    String text3 = this.l;
                    N4.Q item7 = com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment.I(companyStatisticsFragment3, it, text3);
                    com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment.H(companyStatisticsFragment3, item7);
                    h5.a item8 = h5.a.a;
                    com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment4 = this.e;
                    com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment.B(companyStatisticsFragment4);
                    if (animationView != null) {
                        com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment5 = this.e;
                        androidx.recyclerview.widget.RecyclerView recyclerView = com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment.C(companyStatisticsFragment5);
                        if (recyclerView != null) {
                            com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView = this.m;
                            android.widget.ImageView imageView2 = this.n;
                            android.view.View[] array = new android.view.View[3];
                            array[0] = recyclerView;
                            array[1] = collapsingView;
                            array[2] = imageView2;
                            com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$r$b item9 = new com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$r$b(imageView2);
                            item8.n((android.view.View) animationView, array, (t7.a) item9);
                            return;
                        }
                        kotlin.jvm.internal.p.x("recycler");
                        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView2 = this.m;
                        android.widget.ImageView imageView3 = this.n;
                        android.view.View[] array2 = new android.view.View[3];
                        array2[0] = null;
                        array2[1] = collapsingView2;
                        array2[2] = imageView3;
                        com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$r$b item10 = new com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$r$b(imageView3);
                        item8.n((android.view.View) animationView, array2, (t7.a) item10);
                        return;
                    }
                    kotlin.jvm.internal.p.x("progress");
                    com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment6 = this.e;
                    androidx.recyclerview.widget.RecyclerView recyclerView2 = com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment.C(companyStatisticsFragment6);
                    if (recyclerView2 != null) {
                        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView3 = this.m;
                        android.widget.ImageView imageView4 = this.n;
                        android.view.View[] array3 = new android.view.View[3];
                        array3[0] = recyclerView2;
                        array3[1] = collapsingView3;
                        array3[2] = imageView4;
                        com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$r$b item11 = new com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$r$b(imageView4);
                        item8.n((android.view.View) null, array3, (t7.a) item11);
                        return;
                    }
                    kotlin.jvm.internal.p.x("recycler");
                    com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView4 = this.m;
                    android.widget.ImageView imageView5 = this.n;
                    android.view.View[] array4 = new android.view.View[3];
                    array4[0] = null;
                    array4[1] = collapsingView4;
                    array4[2] = imageView5;
                    com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$r$b item12 = new com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$r$b(imageView5);
                    item8.n((android.view.View) null, array4, (t7.a) item12);
                    return;
                }
                return;
            }
            item2.a();
            return;
        }
        android.widget.ImageView imageView6 = this.n;
        com.adguard.android.storage.DatePeriod datePeriod = item.i();
        int value = m2.a.a(datePeriod);
        imageView6.setImageResource(value);
        com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment7 = this.e;
        N4.Q item13 = com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment.D(companyStatisticsFragment7);
        if (item13 == null) {
            Object object3 = it.a();
            V2.f$f item14 = (V2.f$f) object3;
            if (item14 == null) {
                return;
            }
            t1.c item15 = item14.g();
            if (item15 != null) {
                android.widget.TextView textView3 = this.i;
                String text4 = item15.c();
                textView3.setText((CharSequence) text4);
                android.widget.TextView textView4 = this.j;
                String text5 = item15.c();
                textView4.setText((CharSequence) text5);
                android.widget.ImageView imageView7 = this.k;
                java.lang.ref.WeakReference weakReference2 = new java.lang.ref.WeakReference((Object) imageView7);
                com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment8 = this.e;
                V2.f item16 = com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment.E(companyStatisticsFragment8);
                com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$r$a item17 = new com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$r$a(weakReference2);
                item16.k(item15, (kotlin.jvm.functions.Function1) item17);
                com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment9 = this.e;
                String text6 = this.l;
                N4.Q item18 = com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment.I(companyStatisticsFragment9, it, text6);
                com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment.H(companyStatisticsFragment9, item18);
                h5.a item19 = h5.a.a;
                com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment10 = this.e;
                com.adguard.mobile.multikit.common.ui.view.AnimationView animationView2 = com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment.B(companyStatisticsFragment10);
                if (animationView2 != null) {
                    com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment11 = this.e;
                    androidx.recyclerview.widget.RecyclerView recyclerView3 = com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment.C(companyStatisticsFragment11);
                    if (recyclerView3 != null) {
                        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView5 = this.m;
                        android.widget.ImageView imageView8 = this.n;
                        android.view.View[] array5 = new android.view.View[3];
                        array5[0] = recyclerView3;
                        array5[1] = collapsingView5;
                        array5[2] = imageView8;
                        com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$r$b item20 = new com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$r$b(imageView8);
                        item19.n((android.view.View) animationView2, array5, (t7.a) item20);
                        return;
                    }
                    kotlin.jvm.internal.p.x("recycler");
                    com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView6 = this.m;
                    android.widget.ImageView imageView9 = this.n;
                    android.view.View[] array6 = new android.view.View[3];
                    array6[0] = null;
                    array6[1] = collapsingView6;
                    array6[2] = imageView9;
                    com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$r$b item21 = new com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$r$b(imageView9);
                    item19.n((android.view.View) animationView2, array6, (t7.a) item21);
                    return;
                }
                kotlin.jvm.internal.p.x("progress");
                com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment companyStatisticsFragment12 = this.e;
                androidx.recyclerview.widget.RecyclerView recyclerView4 = com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment.C(companyStatisticsFragment12);
                if (recyclerView4 != null) {
                    com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView7 = this.m;
                    android.widget.ImageView imageView10 = this.n;
                    android.view.View[] array7 = new android.view.View[3];
                    array7[0] = recyclerView4;
                    array7[1] = collapsingView7;
                    array7[2] = imageView10;
                    com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$r$b item22 = new com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$r$b(imageView10);
                    item19.n((android.view.View) null, array7, (t7.a) item22);
                    return;
                }
                kotlin.jvm.internal.p.x("recycler");
                com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView8 = this.m;
                android.widget.ImageView imageView11 = this.n;
                android.view.View[] array8 = new android.view.View[3];
                array8[0] = null;
                array8[1] = collapsingView8;
                array8[2] = imageView11;
                com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$r$b item23 = new com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$r$b(imageView11);
                item19.n((android.view.View) null, array8, (t7.a) item23);
                return;
            }
            return;
        }
        item13.a();
    }

    public Object invoke(Object object) {
        C5.b item = (C5.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}

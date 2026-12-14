package com.adguard.android.ui.fragment.statistics;

/** AllSubdomainsStatisticsFragment.kt */
public final class AllSubdomainsStatisticsFragment$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.view.View e;
    public final android.widget.TextView i;
    public final com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment j;
    public final android.view.View k;
    public final com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView l;
    public final String m;
    public final String n;

    public AllSubdomainsStatisticsFragment$c(android.view.View view, android.widget.TextView textView, com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment, android.view.View view2, com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView, String text, String text2) {
        super(1);
        this.e = view;
        this.i = textView;
        this.j = allSubdomainsStatisticsFragment;
        this.k = view2;
        this.l = collapsingView;
        this.m = text;
        this.n = text2;
    }

    public static void a(com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment, String text, String text2, V2.d$a item, android.view.View view) {
        com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$c.e(allSubdomainsStatisticsFragment, text, text2, item, view);
    }

    public static void b(com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment, String text, String text2, V2.d$a item, android.view.View view) {
        com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$c.d(allSubdomainsStatisticsFragment, text, text2, item, view);
    }

    public static final void d(com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment, String text, String text2, V2.d$a item, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) allSubdomainsStatisticsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) text, "$company");
        kotlin.jvm.internal.p.g((Object) text2, "$domain");
        kotlin.jvm.internal.p.g((Object) item, "$configuration");
        kotlin.jvm.internal.p.d((Object) view);
        com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment.L(allSubdomainsStatisticsFragment, text, text2, item, view);
    }

    public static final void e(com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment, String text, String text2, V2.d$a item, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) allSubdomainsStatisticsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) text, "$company");
        kotlin.jvm.internal.p.g((Object) text2, "$domain");
        kotlin.jvm.internal.p.g((Object) item, "$configuration");
        kotlin.jvm.internal.p.d((Object) view);
        com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment.K(allSubdomainsStatisticsFragment, text, text2, item, view);
    }

    public final void c(C5.b holder) {
        kotlin.jvm.internal.p.g((Object) holder, "holder");
        Object object = holder.a();
        V2.d$a item = (V2.d$a) object;
        if (item != null) {
            android.view.View view = this.e;
            com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment = this.j;
            String text = this.m;
            String text2 = this.n;
            l2.n item2 = new l2.n(allSubdomainsStatisticsFragment, text, text2, item);
            view.setOnClickListener((android.view.View.OnClickListener) item2);
            android.widget.TextView textView = this.i;
            com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment2 = this.j;
            String text3 = this.m;
            String text4 = this.n;
            l2.o item3 = new l2.o(allSubdomainsStatisticsFragment2, text3, text4, item);
            ((android.view.View) textView).setOnClickListener((android.view.View.OnClickListener) item3);
            com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment3 = this.j;
            N4.Q item4 = com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment.D(allSubdomainsStatisticsFragment3);
            if (item4 == null) {
                com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment4 = this.j;
                androidx.recyclerview.widget.RecyclerView recyclerView = com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment.E(allSubdomainsStatisticsFragment4);
                if (recyclerView != null) {
                    N4.Q item5 = com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment.J(allSubdomainsStatisticsFragment4, recyclerView, holder);
                    com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment.I(allSubdomainsStatisticsFragment4, item5);
                    h5.a item6 = h5.a.a;
                    com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment5 = this.j;
                    com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment.C(allSubdomainsStatisticsFragment5);
                    if (animationView != null) {
                        com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment6 = this.j;
                        androidx.recyclerview.widget.RecyclerView recyclerView2 = com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment.E(allSubdomainsStatisticsFragment6);
                        if (recyclerView2 != null) {
                            android.view.View view2 = this.e;
                            com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView = this.l;
                            android.view.View[] array = new android.view.View[3];
                            array[0] = recyclerView2;
                            array[1] = view2;
                            array[2] = collapsingView;
                            android.widget.TextView textView2 = this.i;
                            android.view.View view3 = this.k;
                            com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$c$a item7 = new com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$c$a(textView2, item, view3, view2);
                            item6.n((android.view.View) animationView, array, (t7.a) item7);
                            return;
                        }
                        kotlin.jvm.internal.p.x("recyclerView");
                        android.view.View view4 = this.e;
                        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView2 = this.l;
                        android.view.View[] array2 = new android.view.View[3];
                        array2[0] = null;
                        array2[1] = view4;
                        array2[2] = collapsingView2;
                        android.widget.TextView textView3 = this.i;
                        android.view.View view5 = this.k;
                        com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$c$a item8 = new com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$c$a(textView3, item, view5, view4);
                        item6.n((android.view.View) animationView, array2, (t7.a) item8);
                        return;
                    }
                    kotlin.jvm.internal.p.x("preloader");
                    com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment7 = this.j;
                    androidx.recyclerview.widget.RecyclerView recyclerView3 = com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment.E(allSubdomainsStatisticsFragment7);
                    if (recyclerView3 != null) {
                        android.view.View view6 = this.e;
                        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView3 = this.l;
                        android.view.View[] array3 = new android.view.View[3];
                        array3[0] = recyclerView3;
                        array3[1] = view6;
                        array3[2] = collapsingView3;
                        android.widget.TextView textView4 = this.i;
                        android.view.View view7 = this.k;
                        com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$c$a item9 = new com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$c$a(textView4, item, view7, view6);
                        item6.n((android.view.View) null, array3, (t7.a) item9);
                        return;
                    }
                    kotlin.jvm.internal.p.x("recyclerView");
                    android.view.View view8 = this.e;
                    com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView4 = this.l;
                    android.view.View[] array4 = new android.view.View[3];
                    array4[0] = null;
                    array4[1] = view8;
                    array4[2] = collapsingView4;
                    android.widget.TextView textView5 = this.i;
                    android.view.View view9 = this.k;
                    com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$c$a item10 = new com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$c$a(textView5, item, view9, view8);
                    item6.n((android.view.View) null, array4, (t7.a) item10);
                    return;
                }
                kotlin.jvm.internal.p.x("recyclerView");
                N4.Q item11 = com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment.J(allSubdomainsStatisticsFragment4, (androidx.recyclerview.widget.RecyclerView) null, holder);
                com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment.I(allSubdomainsStatisticsFragment4, item11);
                h5.a item12 = h5.a.a;
                com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment8 = this.j;
                com.adguard.mobile.multikit.common.ui.view.AnimationView animationView2 = com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment.C(allSubdomainsStatisticsFragment8);
                if (animationView2 != null) {
                    com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment9 = this.j;
                    androidx.recyclerview.widget.RecyclerView recyclerView4 = com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment.E(allSubdomainsStatisticsFragment9);
                    if (recyclerView4 != null) {
                        android.view.View view10 = this.e;
                        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView5 = this.l;
                        android.view.View[] array5 = new android.view.View[3];
                        array5[0] = recyclerView4;
                        array5[1] = view10;
                        array5[2] = collapsingView5;
                        android.widget.TextView textView6 = this.i;
                        android.view.View view11 = this.k;
                        com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$c$a item13 = new com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$c$a(textView6, item, view11, view10);
                        item12.n((android.view.View) animationView2, array5, (t7.a) item13);
                        return;
                    }
                    kotlin.jvm.internal.p.x("recyclerView");
                    android.view.View view12 = this.e;
                    com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView6 = this.l;
                    android.view.View[] array6 = new android.view.View[3];
                    array6[0] = null;
                    array6[1] = view12;
                    array6[2] = collapsingView6;
                    android.widget.TextView textView7 = this.i;
                    android.view.View view13 = this.k;
                    com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$c$a item14 = new com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$c$a(textView7, item, view13, view12);
                    item12.n((android.view.View) animationView2, array6, (t7.a) item14);
                    return;
                }
                kotlin.jvm.internal.p.x("preloader");
                com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment10 = this.j;
                androidx.recyclerview.widget.RecyclerView recyclerView5 = com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment.E(allSubdomainsStatisticsFragment10);
                if (recyclerView5 != null) {
                    android.view.View view14 = this.e;
                    com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView7 = this.l;
                    android.view.View[] array7 = new android.view.View[3];
                    array7[0] = recyclerView5;
                    array7[1] = view14;
                    array7[2] = collapsingView7;
                    android.widget.TextView textView8 = this.i;
                    android.view.View view15 = this.k;
                    com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$c$a item15 = new com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$c$a(textView8, item, view15, view14);
                    item12.n((android.view.View) null, array7, (t7.a) item15);
                    return;
                }
                kotlin.jvm.internal.p.x("recyclerView");
                android.view.View view16 = this.e;
                com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView8 = this.l;
                android.view.View[] array8 = new android.view.View[3];
                array8[0] = null;
                array8[1] = view16;
                array8[2] = collapsingView8;
                android.widget.TextView textView9 = this.i;
                android.view.View view17 = this.k;
                com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$c$a item16 = new com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$c$a(textView9, item, view17, view16);
                item12.n((android.view.View) null, array8, (t7.a) item16);
                return;
            }
            com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment11 = this.j;
            N4.Q item17 = com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment.D(allSubdomainsStatisticsFragment11);
            if (item17 == null) {
                android.widget.TextView textView10 = this.i;
                com.adguard.android.storage.DatePeriod datePeriod = item.c();
                android.view.View view18 = this.k;
                android.content.Context context = view18.getContext();
                kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
                String text5 = g.e.a(datePeriod, context);
                textView10.setText((CharSequence) text5);
                return;
            }
            item17.a();
            android.widget.TextView textView11 = this.i;
            com.adguard.android.storage.DatePeriod datePeriod2 = item.c();
            android.view.View view19 = this.k;
            android.content.Context context2 = view19.getContext();
            kotlin.jvm.internal.p.f((Object) context2, "getContext(...)");
            String text6 = g.e.a(datePeriod2, context2);
            textView11.setText((CharSequence) text6);
            return;
        }
    }

    public Object invoke(Object object) {
        C5.b item = (C5.b) object;
        this.c(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}

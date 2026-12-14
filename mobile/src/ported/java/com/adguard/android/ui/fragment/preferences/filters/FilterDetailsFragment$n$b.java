package com.adguard.android.ui.fragment.preferences.filters;

/** FilterDetailsFragment.kt */
public final class FilterDetailsFragment$n$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$n$b e;

    static {
        com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$n$b item = new com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$n$b();
        e = item;
    }

    public FilterDetailsFragment$n$b() {
        super(1);
    }

    public final void a(N4.H item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$divider");
        N4.c item2 = item.a();
        Class type = com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$g.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Class type2 = com.adguard.android.ui.fragment.preferences.filters.FilterDetailsFragment$f.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        e7.n item3 = e7.t.a((Object) kClass, (Object) kClass2);
        java.util.List list = f7.q.e((Object) item3);
        item2.g(list);
        N4.d item4 = item.d();
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type2);
        java.util.List list2 = f7.q.e((Object) kClass3);
        item4.g(list2);
        N4.d item5 = item.c();
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.H.b(type2);
        java.util.List list3 = f7.q.e((Object) kClass4);
        item5.g(list3);
    }

    public Object invoke(Object object) {
        N4.H item = (N4.H) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}

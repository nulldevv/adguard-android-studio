package com.adguard.android.ui.fragment.statistics;

/** RequestDetailsFragment.kt */
public final class RequestDetailsFragment$E$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$E$b e;

    static {
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$E$b item = new com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$E$b();
        e = item;
    }

    public RequestDetailsFragment$E$b() {
        super(1);
    }

    public final void a(N4.H item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$divider");
        N4.d item2 = item.c();
        Class type = com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$j.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Class type2 = com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        kotlin.reflect.KClass[] array = new kotlin.reflect.KClass[2];
        array[0] = kClass;
        array[1] = kClass2;
        java.util.List list = f7.q.p((Object[]) array);
        item2.g(list);
        N4.d item3 = item.d();
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type);
        Class type3 = com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$k.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.H.b(type3);
        kotlin.reflect.KClass[] array2 = new kotlin.reflect.KClass[2];
        array2[0] = kClass3;
        array2[1] = kClass4;
        java.util.List list2 = f7.q.p((Object[]) array2);
        item3.g(list2);
    }

    public Object invoke(Object object) {
        N4.H item = (N4.H) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}

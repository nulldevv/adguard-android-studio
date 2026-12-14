package com.adguard.android.ui.fragment;

/** ApplySettingsFragment.kt */
public final class ApplySettingsFragment$k$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.android.ui.fragment.ApplySettingsFragment$k$b e;

    static {
        com.adguard.android.ui.fragment.ApplySettingsFragment$k$b item = new com.adguard.android.ui.fragment.ApplySettingsFragment$k$b();
        e = item;
    }

    public ApplySettingsFragment$k$b() {
        super(1);
    }

    public final void a(N4.H item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$divider");
        N4.d item2 = item.c();
        Class type = com.adguard.android.ui.fragment.ApplySettingsFragment$d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        java.util.List list = f7.q.e((Object) kClass);
        item2.g(list);
        N4.d item3 = item.d();
        Class type2 = com.adguard.android.ui.fragment.ApplySettingsFragment$c.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type);
        Class type3 = com.adguard.android.ui.fragment.ApplySettingsFragment$e.class;
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.H.b(type3);
        kotlin.reflect.KClass[] array = new kotlin.reflect.KClass[3];
        array[0] = kClass2;
        array[1] = kClass3;
        array[2] = kClass4;
        java.util.List list2 = f7.q.p((Object[]) array);
        item3.g(list2);
    }

    public Object invoke(Object object) {
        N4.H item = (N4.H) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}

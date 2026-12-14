package com.adguard.android.ui.fragment;

/** ImportSettingsByLinkFragment.kt */
public final class ImportSettingsByLinkFragment$b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I2.L$d e;

    public ImportSettingsByLinkFragment$b$b(I2.L$d item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        I2.L$d item = it.i();
        if (item == null) {
            I2.L$d item2 = this.e;
            if (item2 == null) {
                boolean flag = kotlin.jvm.internal.p.b((Object) null, (Object) null);
                return Boolean.valueOf(flag);
            }
            Class type = item2.getClass();
            kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
            boolean flag2 = kotlin.jvm.internal.p.b((Object) null, (Object) kClass);
            return Boolean.valueOf(flag2);
        }
        Class type2 = item.getClass();
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        I2.L$d item3 = this.e;
        if (item3 == null) {
            boolean flag3 = kotlin.jvm.internal.p.b((Object) kClass2, (Object) null);
            return Boolean.valueOf(flag3);
        }
        Class type3 = item3.getClass();
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        boolean flag4 = kotlin.jvm.internal.p.b((Object) kClass2, (Object) kClass3);
        return Boolean.valueOf(flag4);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$b item = (com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}

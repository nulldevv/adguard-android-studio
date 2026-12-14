package com.adguard.android.ui.fragment.preferences;

/** AppLanguageFragment.kt */
public final class AppLanguageFragment$e$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final com.adguard.android.ui.fragment.preferences.AppLanguageFragment e;

    public AppLanguageFragment$e$b$a(com.adguard.android.ui.fragment.preferences.AppLanguageFragment appLanguageFragment) {
        super(2);
        this.e = appLanguageFragment;
    }

    public final Boolean a(N4.S item, String query) {
        kotlin.jvm.internal.p.g((Object) item, "$this$filterWithNormalizedQuery");
        kotlin.jvm.internal.p.g((Object) query, "query");
        boolean flag = item instanceof com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b;
        if (!flag) {
            return Boolean.valueOf(false);
        }
        com.adguard.android.ui.fragment.preferences.AppLanguageFragment appLanguageFragment = this.e;
        com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b item2 = (com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b) item;
        int value = item2.k();
        Object[] array = new Object[0];
        String text = com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) appLanguageFragment, value, array, (String) null, 4, (Object) null);
        boolean flag2 = N8.o.N((CharSequence) text, (CharSequence) query, true);
        return Boolean.valueOf(flag2);
    }

    public Object invoke(Object object, Object object2) {
        N4.S item = (N4.S) object;
        String text = (String) object2;
        Boolean item2 = this.a(item, text);
        return item2;
    }
}

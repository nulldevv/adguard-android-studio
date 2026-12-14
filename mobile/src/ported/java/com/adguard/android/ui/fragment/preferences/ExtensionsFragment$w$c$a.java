package com.adguard.android.ui.fragment.preferences;
import e.l;
import C.c;
import C.a;

/** ExtensionsFragment.kt */
public final class ExtensionsFragment$w$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final com.adguard.android.ui.fragment.preferences.ExtensionsFragment i;

    public ExtensionsFragment$w$c$a(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment) {
        super(1);
        this.e = item;
        this.i = extensionsFragment;
    }

    public final CharSequence a(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "$this$set");
        kotlin.jvm.internal.G item = this.e;
        Object object = item.e;
        a item2 = (a) object;
        if (item2 == null) {
            com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment = this.i;
            int value = l.ni;
            Object[] array = new Object[0];
            String text = com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) extensionsFragment, value, array, (String) null, 4, (Object) null);
            return text;
        }
        c item3 = item2.d();
        if (item3 == null) {
            com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment2 = this.i;
            int value2 = l.ni;
            Object[] array2 = new Object[0];
            String text2 = com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) extensionsFragment2, value2, array2, (String) null, 4, (Object) null);
            return text2;
        }
        String text3 = item3.j();
        if (text3 == null) {
            com.adguard.android.ui.fragment.preferences.ExtensionsFragment extensionsFragment3 = this.i;
            int value3 = l.ni;
            Object[] array3 = new Object[0];
            String text4 = com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) extensionsFragment3, value3, array3, (String) null, 4, (Object) null);
            return text4;
        }
        return text3;
    }

    public Object invoke(Object object) {
        android.content.Context context = (android.content.Context) object;
        CharSequence charSequence = this.a(context);
        return charSequence;
    }
}

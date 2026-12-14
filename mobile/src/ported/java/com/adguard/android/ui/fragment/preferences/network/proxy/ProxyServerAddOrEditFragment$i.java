package com.adguard.android.ui.fragment.preferences.network.proxy;
import e.l;
import N8.o;

/** ProxyServerAddOrEditFragment.kt */
public final class ProxyServerAddOrEditFragment$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment e;

    public ProxyServerAddOrEditFragment$i(com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment proxyServerAddOrEditFragment) {
        super(1);
        this.e = proxyServerAddOrEditFragment;
    }

    public final String a(String text) {
        kotlin.jvm.internal.p.g((Object) text, "$this$validateInputAndGetOrShowMistake");
        boolean flag = o.y((CharSequence) text);
        if (!flag) {
            int value = text.length();
            if (value <= 40) {
                return null;
            }
            com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment proxyServerAddOrEditFragment = this.e;
            int value2 = l.Vj;
            Object[] array = new Object[0];
            String text2 = com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) proxyServerAddOrEditFragment, value2, array, (String) null, 4, (Object) null);
            return text2;
        }
        com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment proxyServerAddOrEditFragment2 = this.e;
        int value3 = l.Sj;
        Object[] array2 = new Object[0];
        String text3 = com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) proxyServerAddOrEditFragment2, value3, array2, (String) null, 4, (Object) null);
        return text3;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        String text2 = this.a(text);
        return text2;
    }
}

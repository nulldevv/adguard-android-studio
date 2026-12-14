package com.adguard.android.ui.fragment.preferences.network.proxy;

/** AppsOperatingThroughOutboundProxyFragment.kt */
public final class AppsOperatingThroughOutboundProxyFragment$i$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final kotlin.jvm.functions.Function2 e;

    public AppsOperatingThroughOutboundProxyFragment$i$c$a(kotlin.jvm.functions.Function2 function2) {
        super(2);
        this.e = function2;
    }

    public final Boolean a(N4.S item, String query) {
        kotlin.jvm.internal.p.g((Object) item, "$this$filterWithNormalizedQuery");
        kotlin.jvm.internal.p.g((Object) query, "query");
        boolean flag = item instanceof com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$a;
        if (!flag) {
            boolean flag2 = item instanceof com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b;
            if (!flag2) {
                boolean flag3 = item instanceof com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$d;
                if (!flag3) {
                    return Boolean.valueOf(false);
                }
                com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$d item2 = (com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$d) item;
                C5.b item3 = item2.i();
                Object object = item3.a();
                com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b item4 = (com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b) object;
                if (item4 == null) {
                    return Boolean.valueOf(false);
                }
                kotlin.jvm.functions.Function2 function2 = this.e;
                Object object2 = function2.invoke((Object) item4, (Object) query);
                Boolean item5 = (Boolean) object2;
                boolean flag4 = item5.booleanValue();
                if (flag4 != true) {
                    return Boolean.valueOf(false);
                }
                return Boolean.valueOf(true);
            }
            kotlin.jvm.functions.Function2 function22 = this.e;
            Object object3 = function22.invoke((Object) item, (Object) query);
            Boolean item6 = (Boolean) object3;
            boolean flag5 = item6.booleanValue();
            return Boolean.valueOf(flag5);
        }
        com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$a item7 = (com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$a) item;
        String text = item7.k();
        boolean flag6 = N8.o.N((CharSequence) text, (CharSequence) query, true);
        return Boolean.valueOf(flag6);
    }

    public Object invoke(Object object, Object object2) {
        N4.S item = (N4.S) object;
        String text = (String) object2;
        Boolean item2 = this.a(item, text);
        return item2;
    }
}

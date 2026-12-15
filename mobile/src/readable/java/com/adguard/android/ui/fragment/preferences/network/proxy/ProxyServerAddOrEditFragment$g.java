package com.adguard.android.ui.fragment.preferences.network.proxy;

import G5.e;
import G5.f;
import N8.o;
import android.util.Patterns;
import com.adguard.mobile.multikit.common.ui.extension.i;
import e.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;

/** ProxyServerAddOrEditFragment.kt */
@kotlin.Metadata(
    d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"},
    d2 = {"", "a", "(Ljava/lang/String;)Ljava/lang/String;"},
    k = 3,
    mv = {1, 9, 0}
)
public final class ProxyServerAddOrEditFragment$g extends r implements Function1 {
    public final ProxyServerAddOrEditFragment e;

    public ProxyServerAddOrEditFragment$g(ProxyServerAddOrEditFragment proxyServerAddOrEditFragment) {
        super(1);
        this.e = proxyServerAddOrEditFragment;
    }

    public final String a(String text) {
        p.g(text, "$this$validateInputAndGetOrShowMistake");
        if (o.y(text)) {
            text = i.e(this.e, l.Sj, new Object[0], null, 4, null);
        } else if (!f.d(G5.e.n, text, false, 2, null) && !Patterns.DOMAIN_NAME.matcher(text).matches()) {
            text = i.e(this.e, l.Tj, new Object[0], null, 4, null);
        } else {
            text = null;
        }

        return text;
    }

    public Object invoke(Object value) {
        return this.a((String)value);
    }
}

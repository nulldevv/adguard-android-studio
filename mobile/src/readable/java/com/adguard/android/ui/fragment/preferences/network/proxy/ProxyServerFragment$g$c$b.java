package com.adguard.android.ui.fragment.preferences.network.proxy;

import I0.c;
import N4.S;
import N8.o;
import com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;

/** ProxyServerFragment.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"},
    d2 = {"LN4/S;", "", "query", "", "a", "(LN4/S;Ljava/lang/String;)Ljava/lang/Boolean;"},
    k = 3,
    mv = {1, 9, 0}
)
public final class ProxyServerFragment$g$c$b extends r implements Function2 {
    public static final ProxyServerFragment$g$c$b e = new ProxyServerFragment$g$c$b();

    public ProxyServerFragment$g$c$b() {
        super(2);
    }

    public final Boolean a(S value, String query) {
        p.g(value, "$this$filterWithNormalizedQuery");
        p.g(query, "query");
        ProxyServerFragment$b value2;
        if (value instanceof ProxyServerFragment$b) {
            value2 = (ProxyServerFragment$b)value;
        } else {
            value2 = null;
        }

        boolean flag = false;
        boolean flag2 = flag;
        if (value2 != null) {
            c value3 = value2.j();
            flag2 = flag;
            if (value3 != null) {
                String text = value3.f();
                flag2 = flag;
                if (text != null) {
                    flag2 = flag;
                    if (o.P(text, query, false, 2, null)) {
                        flag2 = true;
                    }
                }
            }
        }

        return flag2;
    }

    public Object invoke(Object value, Object value2) {
        return this.a((S)value, (String)value2);
    }
}

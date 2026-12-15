package com.adguard.android.ui.fragment.preferences.network.proxy;

import I0.c;
import N4.S;
import com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.E;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;

/** ProxyServerFragment.kt */
@kotlin.Metadata(
    d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n\u00a2\u0006\u0004\b\u0002\u0010\u0003"},
    d2 = {"LN4/S;", "Le7/E;", "a", "(LN4/S;)V"},
    k = 3,
    mv = {1, 9, 0}
)
public final class ProxyServerFragment$g$b$a$a extends r implements Function1 {
    public final E e;
    public final ProxyServerFragment i;

    public ProxyServerFragment$g$b$a$a(E value, ProxyServerFragment proxyServerFragment) {
        super(1);
        this.e = value;
        this.i = proxyServerFragment;
    }

    public final void a(S value) {
        p.g(value, "$this$action");
        ProxyServerFragment$b value2;
        if (value instanceof ProxyServerFragment$b) {
            value2 = (ProxyServerFragment$b)value;
        } else {
            value2 = null;
        }

        if (value2 != null) {
            c value3 = value2.j();
            if (value3 != null) {
                this.e.e = ProxyServerFragment.F(this.i).f(value3);
            }
        }
    }

    public Object invoke(Object value) {
        this.a((S)value);
        return e7.E.a;
    }
}

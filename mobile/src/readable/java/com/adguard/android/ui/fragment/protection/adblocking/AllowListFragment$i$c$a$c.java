package com.adguard.android.ui.fragment.protection.adblocking;

import N4.S;
import com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b;
import e7.E;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;
import t7.a;
import t7.o;

/** AllowListFragment.kt */
@kotlin.Metadata(
    d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n\u00a2\u0006\u0004\b\u0002\u0010\u0003"},
    d2 = {"LN4/S;", "Le7/E;", "a", "(LN4/S;)V"},
    k = 3,
    mv = {1, 9, 0}
)
public final class AllowListFragment$i$c$a$c extends r implements Function1 {
    public final o e;
    public final G i;

    public AllowListFragment$i$c$a$c(o value, G value2) {
        super(1);
        this.e = value;
        this.i = value2;
    }

    public final void a(S value) {
        p.g(value, "$this$undo");
        AllowListFragment$b value2;
        if (value instanceof AllowListFragment$b) {
            value2 = (AllowListFragment$b)value;
        } else {
            value2 = null;
        }

        if (value2 != null) {
            this.e.invoke(((a)this.i.e).invoke(), value2.k().a(), value2.j().a());
        }
    }

    public Object invoke(Object value) {
        this.a((S)value);
        return E.a;
    }
}

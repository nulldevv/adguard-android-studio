package com.adguard.android.ui.fragment.protection;

import A2.b;
import J5.a;
import android.view.View;
import e7.E;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.r;

/** BrowsingSecurityFragment.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"},
    d2 = {"", "it", "Le7/E;", "a", "(Z)V"},
    k = 3,
    mv = {1, 9, 0}
)
public final class BrowsingSecurityFragment$e extends r implements Function1 {
    public final BrowsingSecurityFragment e;
    public final View i;

    public BrowsingSecurityFragment$e(BrowsingSecurityFragment browsingSecurityFragment, View view) {
        super(1);
        this.e = browsingSecurityFragment;
        this.i = view;
    }

    public final void a(boolean flag) {
        BrowsingSecurityFragment.I(this.e, this.i);
        b value = BrowsingSecurityFragment.F(this.e);
        if (value != null) {
            value.c();
        }

        BrowsingSecurityFragment$a value2;
        if (flag) {
            value2 = BrowsingSecurityFragment$a.FullFunctionalityAvailable;
        } else {
            value2 = BrowsingSecurityFragment$a.FullFunctionalityUnavailable;
        }

        a value3 = BrowsingSecurityFragment.E(this.e);
        if (value3 != null) {
            value3.a(value2);
        }
    }

    public Object invoke(Object value) {
        this.a((Boolean)value);
        return E.a;
    }
}

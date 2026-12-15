package com.adguard.android.ui.fragment.protection.dns;

import E4.e;
import android.view.View;
import com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT;
import e.l;
import e7.E;
import h2.B;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.r;
import y.b;
import y4.p;

/** DnsFiltersFragment.kt */
@kotlin.Metadata(
    d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\b\u0002\u0010\u0003"},
    d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"},
    k = 3,
    mv = {1, 9, 0}
)
public final class DnsFiltersFragment$u$b$a extends r implements Function1 {
    public final G e;
    public final G i;

    public DnsFiltersFragment$u$b$a(G value, G value2) {
        super(1);
        this.e = value;
        this.i = value2;
    }

    public static void a(G value, G value2, View view, p value3) {
        c(value, value2, view, value3);
    }

    public static final void c(G value, G value2, View view, p value3) {
        kotlin.jvm.internal.p.g(value, "$input");
        kotlin.jvm.internal.p.g(value2, "$filterInfo");
        kotlin.jvm.internal.p.g(view, "view");
        kotlin.jvm.internal.p.g(value3, "<anonymous parameter 1>");
        boolean flag = view instanceof ConstructLEIT;
        ConstructLEIT constructLEIT = null;
        ConstructLEIT constructLEIT2;
        if (flag) {
            constructLEIT2 = (ConstructLEIT)view;
        } else {
            constructLEIT2 = null;
        }

        if (constructLEIT2 != null) {
            b value4 = (b)value2.e;
            if (value4 != null) {
                constructLEIT2.setText(value4.c());
            }

            constructLEIT2.setHint(l.Zt);
            constructLEIT = constructLEIT2;
        }

        value.e = constructLEIT;
    }

    public final void b(e value) {
        kotlin.jvm.internal.p.g(value, "$this$customView");
        value.a(new B(this.e, this.i));
    }

    public Object invoke(Object value) {
        this.b((e)value);
        return E.a;
    }
}

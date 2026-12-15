package com.adguard.android.ui.fragment.preferences.filters;

import D.a;
import E4.e;
import android.view.View;
import com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT;
import e.f;
import e7.E;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.r;
import y4.p;

/** FiltersGroupFragment.kt */
@kotlin.Metadata(
    d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\b\u0002\u0010\u0003"},
    d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"},
    k = 3,
    mv = {1, 9, 0}
)
public final class FiltersGroupFragment$n$c$a extends r implements Function1 {
    public final G e;
    public final G i;
    public final G j;

    public FiltersGroupFragment$n$c$a(G value, G value2, G value3) {
        super(1);
        this.e = value;
        this.i = value2;
        this.j = value3;
    }

    public static void a(G value, G value2, G value3, View view, p value4) {
        c(value, value2, value3, view, value4);
    }

    public static final void c(G value, G value2, G value3, View view, p value4) {
        kotlin.jvm.internal.p.g(value, "$input");
        kotlin.jvm.internal.p.g(value2, "$checkBox");
        kotlin.jvm.internal.p.g(value3, "$filterInfo");
        kotlin.jvm.internal.p.g(view, "v");
        kotlin.jvm.internal.p.g(value4, "<anonymous parameter 1>");
        View view2 = view.findViewById(f.d6);
        ConstructLEIT constructLEIT = (ConstructLEIT)view2;
        a value5 = (a)value3.e;
        if (value5 != null) {
            constructLEIT.setText(value5.c());
        }

        value.e = view2;
        value2.e = view.findViewById(f.b2);
    }

    public final void b(e value) {
        kotlin.jvm.internal.p.g(value, "$this$customView");
        value.a(new X1.r(this.e, this.i, this.j));
    }

    public Object invoke(Object value) {
        this.b((e)value);
        return E.a;
    }
}

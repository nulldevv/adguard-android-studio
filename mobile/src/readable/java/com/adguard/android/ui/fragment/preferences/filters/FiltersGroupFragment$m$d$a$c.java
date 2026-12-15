package com.adguard.android.ui.fragment.preferences.filters;

import C5.b;
import N4.S;
import com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.E;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;

/** FiltersGroupFragment.kt */
@kotlin.Metadata(
    d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n\u00a2\u0006\u0004\b\u0002\u0010\u0003"},
    d2 = {"LN4/S;", "Le7/E;", "a", "(LN4/S;)V"},
    k = 3,
    mv = {1, 9, 0}
)
public final class FiltersGroupFragment$m$d$a$c extends r implements Function1 {
    public final b e;
    public final FiltersGroupFragment i;
    public final E j;
    public final G k;

    public FiltersGroupFragment$m$d$a$c(b value, FiltersGroupFragment filtersGroupFragment, E value2, G value3) {
        super(1);
        this.e = value;
        this.i = filtersGroupFragment;
        this.j = value2;
        this.k = value3;
    }

    public final void a(S value) {
        p.g(value, "$this$undo");
        FiltersGroupFragment$c value2;
        if (value instanceof FiltersGroupFragment$c) {
            value2 = (FiltersGroupFragment$c)value;
        } else {
            value2 = null;
        }

        if (value2 != null) {
            b value3 = this.e;
            FiltersGroupFragment filtersGroupFragment = this.i;
            E value4 = this.j;
            G value5 = this.k;
            value3.d();
            FiltersGroupFragment.E(filtersGroupFragment).g(value2.k(), value4.e, (String)value5.e);
        }
    }

    public Object invoke(Object value) {
        this.a((S)value);
        return e7.E.a;
    }
}

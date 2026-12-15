package com.adguard.android.ui.fragment.statistics;

import N4.P$b;
import android.view.View;
import com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI;
import d3.a;
import e7.E;
import java.util.Map;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;
import t7.o;

/** FilterRequestsFragment.kt */
@kotlin.Metadata(
    d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n\u00a2\u0006\u0004\b\b\u0010\t"},
    d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"},
    k = 3,
    mv = {1, 9, 0}
)
public final class FilterRequestsFragment$e$g$a extends r implements o {
    public final int e;
    public final FilterRequestsFragment i;
    public final a j;

    public FilterRequestsFragment$e$g$a(int number, FilterRequestsFragment filterRequestsFragment, a value) {
        super(3);
        this.e = number;
        this.i = filterRequestsFragment;
        this.j = value;
    }

    public final void a(N4.e0$a value, View view, P$b value2) {
        p.g(value, "$this$null");
        p.g(view, "view");
        p.g(value2, "<anonymous parameter 1>");
        ConstructCTI constructCTI;
        if (view instanceof ConstructCTI) {
            constructCTI = (ConstructCTI)view;
        } else {
            constructCTI = null;
        }

        if (constructCTI != null) {
            int number = this.e;
            FilterRequestsFragment filterRequestsFragment = this.i;
            a value3 = this.j;
            constructCTI.setMiddleTitle(number);
            constructCTI.t(FilterRequestsFragment.L(filterRequestsFragment).j().contains(value3), new com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g$a$a(filterRequestsFragment, value3));
            constructCTI.setCompoundButtonTalkback(number);
            Map map = FilterRequestsFragment.I(filterRequestsFragment);
            Object value4 = map.get(value3);
            Object value5 = value4;
            if (value4 == null) {
                value5 = new C5.b(null, 1, null);
                map.put(value3, value5);
            }

            ((C5.b)value5).e(new com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g$a$b(constructCTI));
        }
    }

    public Object invoke(Object value, Object value2, Object value3) {
        this.a((N4.e0$a)value, (View)value2, (P$b)value3);
        return E.a;
    }
}

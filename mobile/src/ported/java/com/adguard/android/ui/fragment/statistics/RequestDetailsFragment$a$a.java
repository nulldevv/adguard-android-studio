package com.adguard.android.ui.fragment.statistics;
import t7.o;
import t7.a;
import m3.P;
import m3.N;
import l2.d0;
import e7.E;
import e.l;
import e.f;
import T2.k;
import T2.c;
import N4.e0$a;
import N4.P$b;

/** RequestDetailsFragment.kt */
public final class RequestDetailsFragment$a$a extends kotlin.jvm.internal.r implements o {
    public final c e;
    public final com.adguard.android.ui.fragment.statistics.RequestDetailsFragment i;

    public RequestDetailsFragment$a$a(c item, com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment) {
        super(3);
        this.e = item;
        this.i = requestDetailsFragment;
    }

    public static void a(com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment, c item, android.view.View view) {
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$a$a.c(requestDetailsFragment, item, view);
    }

    public static final void c(com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment, c item, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) requestDetailsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) item, "$filterRuleAction");
        N item2 = com.adguard.android.ui.fragment.statistics.RequestDetailsFragment.M(requestDetailsFragment);
        P item3 = item2.getBackground();
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$a$a$a item4 = new com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$a$a$a(requestDetailsFragment, item);
        item3.d((a) item4);
    }

    public final void b(e0$a item, android.view.View view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "<anonymous parameter 0>");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = f.K0;
        android.view.View view2 = item.b(value);
        android.widget.Button button = (android.widget.Button) view2;
        if (button == null) {
            return;
        }
        c item3 = this.e;
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment = this.i;
        k item4 = item3.Z();
        int[] array = com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$a$a$b.a;
        int value2 = ((Enum) item4).ordinal();
        int value3 = array[value2];
        if (value3 == 1) {
            int value4 = l.Ev;
            ((android.widget.TextView) button).setText(value4);
            d0 item5 = new d0(requestDetailsFragment, item3);
            ((android.view.View) button).setOnClickListener((android.view.View.OnClickListener) item5);
            return;
        }
        if (value3 != 2) {
            e7.l item6 = new e7.l();
            throw item6;
        }
        int value5 = l.Fv;
        ((android.widget.TextView) button).setText(value5);
        d0 item7 = new d0(requestDetailsFragment, item3);
        ((android.view.View) button).setOnClickListener((android.view.View.OnClickListener) item7);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        e0$a item = (e0$a) object;
        android.view.View view = (android.view.View) object2;
        P$b item2 = (P$b) object3;
        this.b(item, view, item2);
        E item3 = E.a;
        return item3;
    }
}

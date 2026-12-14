package com.adguard.android.ui.fragment.protection.firewall;
import t7.o;
import e7.E;
import e.f;
import N4.e0$a;
import N4.P$b;

/** FirewallRuleDetailsFragment.kt */
public final class FirewallRuleDetailsFragment$s$a extends kotlin.jvm.internal.r implements o {
    public final int e;
    public final Integer i;
    public final boolean j;

    public FirewallRuleDetailsFragment$s$a(int value, Integer integer, boolean flag) {
        super(3);
        this.e = value;
        this.i = integer;
        this.j = flag;
    }

    public final void a(e0$a item, android.view.View view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = f.E2;
        android.view.View view2 = view.findViewById(value);
        android.widget.TextView textView = (android.widget.TextView) view2;
        if (textView == null) {
            int value2 = f.F2;
            android.view.View view3 = view.findViewById(value2);
            Integer integer = this.i;
            boolean flag = this.j;
            android.widget.TextView textView2 = (android.widget.TextView) view3;
            if (integer == null) {
                ((android.view.View) textView2).setVisibility(8);
                return;
            }
            if (!flag) {
                ((android.view.View) textView2).setVisibility(8);
                return;
            }
            ((android.view.View) textView2).setVisibility(0);
            int value3 = integer.intValue();
            textView2.setText(value3);
            return;
        }
        int value4 = this.e;
        textView.setText(value4);
        int value5 = f.F2;
        android.view.View view4 = view.findViewById(value5);
        Integer integer2 = this.i;
        boolean flag2 = this.j;
        android.widget.TextView textView3 = (android.widget.TextView) view4;
        if (integer2 == null) {
            ((android.view.View) textView3).setVisibility(8);
            return;
        }
        if (!flag2) {
            ((android.view.View) textView3).setVisibility(8);
            return;
        }
        ((android.view.View) textView3).setVisibility(0);
        int value6 = integer2.intValue();
        textView3.setText(value6);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        e0$a item = (e0$a) object;
        android.view.View view = (android.view.View) object2;
        P$b item2 = (P$b) object3;
        this.a(item, view, item2);
        E item3 = E.a;
        return item3;
    }
}

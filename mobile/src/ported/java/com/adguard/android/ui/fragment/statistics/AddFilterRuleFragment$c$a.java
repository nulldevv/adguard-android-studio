package com.adguard.android.ui.fragment.statistics;
import t7.o;
import e7.E;
import e.f;
import N4.e0$a;
import N4.P$b;

/** AddFilterRuleFragment.kt */
public final class AddFilterRuleFragment$c$a extends kotlin.jvm.internal.r implements o {
    public final int e;

    public AddFilterRuleFragment$c$a(int value) {
        super(3);
        this.e = value;
    }

    public final void a(e0$a item, android.view.View view, P$b assistant) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) assistant, "assistant");
        int value = f.i9;
        android.view.View view2 = item.b(value);
        android.widget.TextView textView = (android.widget.TextView) view2;
        if (textView == null) {
            return;
        }
        int value2 = this.e;
        textView.setText(value2);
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

package com.adguard.android.ui.fragment.preferences;

/** AppDetailsFragment.kt */
public final class AppDetailsFragment$l$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.D e;
    public final android.widget.TextView i;
    public final kotlin.jvm.internal.D j;
    public final kotlin.jvm.internal.D k;
    public final kotlin.jvm.internal.D l;
    public final kotlin.jvm.internal.D m;

    public AppDetailsFragment$l$b$a(kotlin.jvm.internal.D item, android.widget.TextView textView, kotlin.jvm.internal.D item2, kotlin.jvm.internal.D item3, kotlin.jvm.internal.D item4, kotlin.jvm.internal.D item5) {
        super(1);
        this.e = item;
        this.i = textView;
        this.j = item2;
        this.k = item3;
        this.l = item4;
        this.m = item5;
    }

    public final void a(boolean flag) {
        kotlin.jvm.internal.D item = this.e;
        item.e = flag;
        android.widget.TextView textView = this.i;
        if (flag) {
            textView.setEnabled(true);
            return;
        }
        kotlin.jvm.internal.D item2 = this.j;
        boolean flag2 = item2.e;
        if (flag2) {
            textView.setEnabled(true);
            return;
        }
        kotlin.jvm.internal.D item3 = this.k;
        boolean flag3 = item3.e;
        if (flag3) {
            textView.setEnabled(true);
            return;
        }
        kotlin.jvm.internal.D item4 = this.l;
        boolean flag4 = item4.e;
        if (flag4) {
            textView.setEnabled(true);
            return;
        }
        kotlin.jvm.internal.D item5 = this.m;
        boolean flag5 = item5.e;
        if (!flag5) {
            textView.setEnabled(false);
            return;
        }
        textView.setEnabled(true);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}

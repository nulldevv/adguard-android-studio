package com.adguard.android.ui.fragment.preferences;

/** AppsManagementFragment.kt */
public final class AppsManagementFragment$t$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.D e;
    public final android.widget.Button i;
    public final kotlin.jvm.internal.D j;
    public final kotlin.jvm.internal.D k;
    public final kotlin.jvm.internal.D l;
    public final kotlin.jvm.internal.D m;

    public AppsManagementFragment$t$a$a(kotlin.jvm.internal.D item, android.widget.Button button, kotlin.jvm.internal.D item2, kotlin.jvm.internal.D item3, kotlin.jvm.internal.D item4, kotlin.jvm.internal.D item5) {
        super(1);
        this.e = item;
        this.i = button;
        this.j = item2;
        this.k = item3;
        this.l = item4;
        this.m = item5;
    }

    public final void a(boolean flag) {
        kotlin.jvm.internal.D item = this.e;
        item.e = flag;
        android.widget.Button button = this.i;
        if (flag) {
            ((android.view.View) button).setEnabled(true);
            return;
        }
        kotlin.jvm.internal.D item2 = this.j;
        boolean flag2 = item2.e;
        if (flag2) {
            ((android.view.View) button).setEnabled(true);
            return;
        }
        kotlin.jvm.internal.D item3 = this.k;
        boolean flag3 = item3.e;
        if (flag3) {
            ((android.view.View) button).setEnabled(true);
            return;
        }
        kotlin.jvm.internal.D item4 = this.l;
        boolean flag4 = item4.e;
        if (flag4) {
            ((android.view.View) button).setEnabled(true);
            return;
        }
        kotlin.jvm.internal.D item5 = this.m;
        boolean flag5 = item5.e;
        if (!flag5) {
            ((android.view.View) button).setEnabled(false);
            return;
        }
        ((android.view.View) button).setEnabled(true);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}

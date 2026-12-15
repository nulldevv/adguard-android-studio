package com.adguard.android.ui.fragment.preferences;

import android.view.View;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;

/** AppsManagementFragment.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"},
    d2 = {"Landroid/view/View;", "it", "", "a", "(Landroid/view/View;)Ljava/lang/Integer;"},
    k = 3,
    mv = {1, 9, 0}
)
public final class AppsManagementFragment$m$a$a extends r implements Function1 {
    public final G e;
    public final AppsManagementFragment i;
    public final boolean j;
    public final int k;
    public final int l;

    public AppsManagementFragment$m$a$a(G value, AppsManagementFragment appsManagementFragment, boolean flag, int number, int number2) {
        super(1);
        this.e = value;
        this.i = appsManagementFragment;
        this.j = flag;
        this.k = number;
        this.l = number2;
    }

    public final Integer a(View it) {
        p.g(it, "it");
        this.e.e = AppsManagementFragment.S(this.i).G();
        int number;
        if (this.j) {
            number = this.k;
        } else {
            number = this.l;
        }

        return number;
    }

    public Object invoke(Object value) {
        return this.a((View)value);
    }
}

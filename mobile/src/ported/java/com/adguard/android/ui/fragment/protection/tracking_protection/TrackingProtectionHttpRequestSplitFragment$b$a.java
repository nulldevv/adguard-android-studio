package com.adguard.android.ui.fragment.protection.tracking_protection;
import t7.o;
import p5.c;
import e7.E;
import e.l;
import N4.e0$a;
import N4.P$b;

/** TrackingProtectionHttpRequestSplitFragment.kt */
public final class TrackingProtectionHttpRequestSplitFragment$b$a extends kotlin.jvm.internal.r implements o {
    public final int e;
    public final android.util.Range i;
    public final kotlin.jvm.functions.Function1 j;

    public TrackingProtectionHttpRequestSplitFragment$b$a(int value, android.util.Range range, kotlin.jvm.functions.Function1 function1) {
        super(3);
        this.e = value;
        this.i = range;
        this.j = function1;
    }

    public final void a(e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$bindViewHolder");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = this.e;
        String text = String.valueOf(value);
        view.setText((CharSequence) text);
        android.content.Context context = ((android.view.View) view).getContext();
        int value2 = l.XB;
        android.util.Range range = this.i;
        Comparable comparable = range.getLower();
        android.util.Range range2 = this.i;
        Comparable comparable2 = range2.getUpper();
        Object[] array = new Object[] {comparable, comparable2};
        String text2 = context.getString(value2, array);
        kotlin.jvm.internal.p.f((Object) text2, "getString(...)");
        view.setLabelText((CharSequence) text2);
        kotlin.jvm.functions.Function1 function1 = this.j;
        android.util.Range range3 = this.i;
        com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$b$a$a item3 = new com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$b$a$a(view, function1, range3);
        ((c) view).k((android.text.TextWatcher) item3);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        e0$a item = (e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object2;
        P$b item2 = (P$b) object3;
        this.a(item, constructLEIT, item2);
        E item3 = E.a;
        return item3;
    }
}

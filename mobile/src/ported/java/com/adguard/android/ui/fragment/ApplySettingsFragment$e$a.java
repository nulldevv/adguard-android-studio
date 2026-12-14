package com.adguard.android.ui.fragment;
import t7.o;
import t7.a;
import e7.E;
import e.f;
import N4.e0$a;
import N4.P$b;

/** ApplySettingsFragment.kt */
public final class ApplySettingsFragment$e$a extends kotlin.jvm.internal.r implements o {
    public final kotlin.jvm.functions.Function1 e;
    public final a i;
    public final com.adguard.android.ui.fragment.ApplySettingsFragment j;
    public final java.util.List k;
    public final int l;
    public final kotlin.jvm.functions.Function1 m;

    public ApplySettingsFragment$e$a(kotlin.jvm.functions.Function1 function1, a item, com.adguard.android.ui.fragment.ApplySettingsFragment applySettingsFragment, java.util.List list, int value, kotlin.jvm.functions.Function1 function12) {
        super(3);
        this.e = function1;
        this.i = item;
        this.j = applySettingsFragment;
        this.k = list;
        this.l = value;
        this.m = function12;
    }

    public final void a(e0$a item, android.view.View view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = f.B9;
        android.view.View view2 = view.findViewById(value);
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) view2;
        if (constructLEIT == null) {
            return;
        }
        kotlin.jvm.functions.Function1 function1 = this.e;
        a item3 = this.i;
        com.adguard.android.ui.fragment.ApplySettingsFragment applySettingsFragment = this.j;
        java.util.List list = this.k;
        int value2 = this.l;
        kotlin.jvm.functions.Function1 function12 = this.m;
        com.adguard.android.ui.fragment.ApplySettingsFragment$e$a$c item4 = new com.adguard.android.ui.fragment.ApplySettingsFragment$e$a$c(applySettingsFragment, item3, list, function1, value2, constructLEIT, function12);
        com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText = constructLEIT.getEditTextView();
        if (constructEditText == null) {
            com.adguard.android.ui.fragment.ApplySettingsFragment$e$a$b item5 = new com.adguard.android.ui.fragment.ApplySettingsFragment$e$a$b((a) item4);
            constructLEIT.setEndIconClickListener((a) item5);
            Object object = item3.invoke();
            Object object2 = function1.invoke(object);
            CharSequence charSequence = (CharSequence) object2;
            constructLEIT.setText(charSequence);
            return;
        }
        com.adguard.android.ui.fragment.ApplySettingsFragment$e$a$a item6 = new com.adguard.android.ui.fragment.ApplySettingsFragment$e$a$a((a) item4);
        ((android.view.View) constructEditText).setOnTouchListener((android.view.View.OnTouchListener) item6);
        com.adguard.android.ui.fragment.ApplySettingsFragment$e$a$b item7 = new com.adguard.android.ui.fragment.ApplySettingsFragment$e$a$b((a) item4);
        constructLEIT.setEndIconClickListener((a) item7);
        Object object3 = item3.invoke();
        Object object4 = function1.invoke(object3);
        CharSequence charSequence2 = (CharSequence) object4;
        constructLEIT.setText(charSequence2);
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

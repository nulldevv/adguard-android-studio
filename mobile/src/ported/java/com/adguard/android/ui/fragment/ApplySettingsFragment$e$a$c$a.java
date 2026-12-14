package com.adguard.android.ui.fragment;

/** ApplySettingsFragment.kt */
public final class ApplySettingsFragment$e$a$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT e;
    public final kotlin.jvm.functions.Function1 i;
    public final kotlin.jvm.functions.Function1 j;

    public ApplySettingsFragment$e$a$c$a(com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function12) {
        super(1);
        this.e = constructLEIT;
        this.i = function1;
        this.j = function12;
    }

    public final void a(Enum it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = this.e;
        kotlin.jvm.functions.Function1 function1 = this.i;
        Object object = function1.invoke((Object) it);
        CharSequence charSequence = (CharSequence) object;
        constructLEIT.setText(charSequence);
        kotlin.jvm.functions.Function1 function12 = this.j;
        function12.invoke((Object) it);
    }

    public Object invoke(Object object) {
        Enum item = (Enum) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}

package com.adguard.android.ui.fragment.low_level;
import t7.o;
import p5.c;
import e7.E;
import e.f;
import N4.e0$a;
import N4.P$b;

/** LowLevelPreferencesBlockingModeDetailsFragment.kt */
public final class LowLevelPreferencesBlockingModeDetailsFragment$c$a extends kotlin.jvm.internal.r implements o {
    public final CharSequence e;
    public final com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment i;
    public final CharSequence j;

    public LowLevelPreferencesBlockingModeDetailsFragment$c$a(CharSequence charSequence, com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment, CharSequence charSequence2) {
        super(3);
        this.e = charSequence;
        this.i = lowLevelPreferencesBlockingModeDetailsFragment;
        this.j = charSequence2;
    }

    public final void a(e0$a item, android.view.View view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = f.g6;
        android.view.View view2 = view.findViewById(value);
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) view2;
        if (constructLEIT == null) {
            int value2 = f.h6;
            android.view.View view3 = view.findViewById(value2);
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT2 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) view3;
            if (constructLEIT2 == null) {
                return;
            }
            CharSequence charSequence = this.j;
            com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment = this.i;
            constructLEIT2.setInputType(1);
            constructLEIT2.setText(charSequence);
            com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c$a$b item3 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c$a$b(constructLEIT2, lowLevelPreferencesBlockingModeDetailsFragment);
            ((c) constructLEIT2).k((android.text.TextWatcher) item3);
            return;
        }
        CharSequence charSequence2 = this.e;
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment2 = this.i;
        constructLEIT.setInputType(1);
        constructLEIT.setText(charSequence2);
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c$a$a item4 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c$a$a(constructLEIT, lowLevelPreferencesBlockingModeDetailsFragment2);
        ((c) constructLEIT).k((android.text.TextWatcher) item4);
        int value3 = f.h6;
        android.view.View view4 = view.findViewById(value3);
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT3 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) view4;
        if (constructLEIT3 == null) {
            return;
        }
        CharSequence charSequence3 = this.j;
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment3 = this.i;
        constructLEIT3.setInputType(1);
        constructLEIT3.setText(charSequence3);
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c$a$b item5 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c$a$b(constructLEIT3, lowLevelPreferencesBlockingModeDetailsFragment3);
        ((c) constructLEIT3).k((android.text.TextWatcher) item5);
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

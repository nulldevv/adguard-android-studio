package com.adguard.android.ui.fragment.low_level;
import t7.o;
import p5.c;
import e7.E;
import e.l;
import N4.e0$a;
import N4.P$b;

/** LowLevelPreferencesFallbackUpstreamsDetailsFragment.kt */
public final class LowLevelPreferencesFallbackUpstreamsDetailsFragment$c$a extends kotlin.jvm.internal.r implements o {
    public final int e;
    public final String i;
    public final com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment j;
    public final kotlin.jvm.functions.Function1 k;

    public LowLevelPreferencesFallbackUpstreamsDetailsFragment$c$a(int value, String text, com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment lowLevelPreferencesFallbackUpstreamsDetailsFragment, kotlin.jvm.functions.Function1 function1) {
        super(3);
        this.e = value;
        this.i = text;
        this.j = lowLevelPreferencesFallbackUpstreamsDetailsFragment;
        this.k = function1;
    }

    public final void a(e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$bindViewHolder");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = this.e;
        view.setLabelText(value);
        int value2 = l.To;
        view.setHint(value2);
        view.setInputType(0x20001);
        String text = this.i;
        view.setText((CharSequence) text);
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment lowLevelPreferencesFallbackUpstreamsDetailsFragment = this.j;
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment.I(lowLevelPreferencesFallbackUpstreamsDetailsFragment, view);
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment lowLevelPreferencesFallbackUpstreamsDetailsFragment2 = this.j;
        String text2 = this.i;
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment.H(lowLevelPreferencesFallbackUpstreamsDetailsFragment2, text2);
        kotlin.jvm.functions.Function1 function1 = this.k;
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$c$a$a item3 = new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$c$a$a(function1, view);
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

package com.adguard.android.ui.fragment.preferences;
import y4.d$b;
import y4.b;
import v.a;
import i5.d;
import e7.E;
import e.l;
import W1.h0;
import D4.j;
import D4.e;

/** DevOnlyFragment.kt */
public final class DevOnlyFragment$g$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final com.adguard.android.ui.fragment.preferences.DevOnlyFragment i;

    public DevOnlyFragment$g$b$a(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.DevOnlyFragment devOnlyFragment) {
        super(1);
        this.e = item;
        this.i = devOnlyFragment;
    }

    public static void a(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.DevOnlyFragment devOnlyFragment, b item2, j item3) {
        com.adguard.android.ui.fragment.preferences.DevOnlyFragment$g$b$a.c(item, devOnlyFragment, item2, item3);
    }

    private static final void c(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.DevOnlyFragment devOnlyFragment, b dialog, j item2) {
        kotlin.jvm.internal.p.g((Object) item, "$editInput");
        kotlin.jvm.internal.p.g((Object) devOnlyFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        Object object = item.e;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object;
        if (constructLEIT == null) {
            if (0 != 0) {
                return;
            }
            ((y4.d) dialog).dismiss();
            return;
        }
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT2 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object;
        if (constructLEIT2 == null) {
            a item3 = com.adguard.android.ui.fragment.preferences.DevOnlyFragment.J(devOnlyFragment);
            item3.e("");
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI = com.adguard.android.ui.fragment.preferences.DevOnlyFragment.I(devOnlyFragment);
            if (constructITI == null) {
                ((y4.d) dialog).dismiss();
                E item4 = E.a;
                if (item4 != null) {
                    return;
                }
                ((y4.d) dialog).dismiss();
                return;
            }
            constructITI.setMiddleSummary("");
            ((y4.d) dialog).dismiss();
            E item5 = E.a;
            if (item5 != null) {
                return;
            }
            ((y4.d) dialog).dismiss();
            return;
        }
        String text = constructLEIT2.getTrimmedText();
        if (text != null) {
            a item6 = com.adguard.android.ui.fragment.preferences.DevOnlyFragment.J(devOnlyFragment);
            item6.e(text);
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI2 = com.adguard.android.ui.fragment.preferences.DevOnlyFragment.I(devOnlyFragment);
            if (constructITI2 == null) {
                ((y4.d) dialog).dismiss();
                E item7 = E.a;
                if (item7 != null) {
                    return;
                }
                ((y4.d) dialog).dismiss();
                return;
            }
            constructITI2.setMiddleSummary(text);
            ((y4.d) dialog).dismiss();
            E item8 = E.a;
            if (item8 != null) {
                return;
            }
            ((y4.d) dialog).dismiss();
            return;
        }
        a item9 = com.adguard.android.ui.fragment.preferences.DevOnlyFragment.J(devOnlyFragment);
        item9.e("");
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI3 = com.adguard.android.ui.fragment.preferences.DevOnlyFragment.I(devOnlyFragment);
        if (constructITI3 == null) {
            ((y4.d) dialog).dismiss();
            E item10 = E.a;
            if (item10 != null) {
                return;
            }
            ((y4.d) dialog).dismiss();
            return;
        }
        constructITI3.setMiddleSummary("");
        ((y4.d) dialog).dismiss();
        E item11 = E.a;
        if (item11 != null) {
            return;
        }
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.d();
        int value = l.cz;
        item2.h(value);
        kotlin.jvm.internal.G item3 = this.e;
        com.adguard.android.ui.fragment.preferences.DevOnlyFragment devOnlyFragment = this.i;
        h0 item4 = new h0(item3, devOnlyFragment);
        item.e((d$b) item4);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}

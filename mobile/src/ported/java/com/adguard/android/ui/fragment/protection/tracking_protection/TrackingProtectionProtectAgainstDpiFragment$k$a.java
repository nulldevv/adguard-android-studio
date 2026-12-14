package com.adguard.android.ui.fragment.protection.tracking_protection;
import y4.d;
import k2.g;
import e7.E;
import e.l;
import e.f;
import a5.h;
import a5.b;
import N8.o;
import I2.a0;
import D4.s;
import D4.i;

/** TrackingProtectionProtectAgainstDpiFragment.kt */
public final class TrackingProtectionProtectAgainstDpiFragment$k$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final int i;
    public final com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment j;

    public TrackingProtectionProtectAgainstDpiFragment$k$a(String text, int value, com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment) {
        super(1);
        this.e = text;
        this.i = value;
        this.j = trackingProtectionProtectAgainstDpiFragment;
    }

    public static void a(String text, int value, com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment, android.view.View view, y4.b item) {
        com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$k$a.d(text, value, trackingProtectionProtectAgainstDpiFragment, view, item);
    }

    public static void b(com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT, com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment, y4.b item, android.view.View view) {
        com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$k$a.e(constructLEIT, trackingProtectionProtectAgainstDpiFragment, item, view);
    }

    public static final void d(String text, int value, com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment, android.view.View view, y4.b dialog) {
        kotlin.jvm.internal.p.g((Object) trackingProtectionProtectAgainstDpiFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        int value2 = f.d6;
        android.view.View view2 = view.findViewById(value2);
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) view2;
        if (constructLEIT == null) {
            if (text == null) {
                int value3 = f.C1;
                android.view.View view3 = view.findViewById(value3);
                android.widget.Button button = (android.widget.Button) view3;
                if (button == null) {
                    return;
                }
                g item = new g((com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) null, trackingProtectionProtectAgainstDpiFragment, dialog);
                ((android.view.View) button).setOnClickListener((android.view.View.OnClickListener) item);
                return;
            }
            int value4 = f.x3;
            android.view.View view4 = view.findViewById(value4);
            android.widget.TextView textView = (android.widget.TextView) view4;
            if (textView == null) {
                int value5 = f.C1;
                android.view.View view5 = view.findViewById(value5);
                android.widget.Button button2 = (android.widget.Button) view5;
                if (button2 == null) {
                    return;
                }
                g item2 = new g((com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) null, trackingProtectionProtectAgainstDpiFragment, dialog);
                ((android.view.View) button2).setOnClickListener((android.view.View.OnClickListener) item2);
                return;
            }
            kotlin.jvm.internal.p.d((Object) textView);
            textView.setText((CharSequence) text);
            ((android.view.View) textView).setVisibility(0);
            int value6 = f.C1;
            android.view.View view6 = view.findViewById(value6);
            android.widget.Button button3 = (android.widget.Button) view6;
            if (button3 == null) {
                return;
            }
            g item3 = new g((com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) null, trackingProtectionProtectAgainstDpiFragment, dialog);
            ((android.view.View) button3).setOnClickListener((android.view.View.OnClickListener) item3);
            return;
        }
        String text2 = String.valueOf(value);
        constructLEIT.setText((CharSequence) text2);
        if (text == null) {
            int value7 = f.C1;
            android.view.View view7 = view.findViewById(value7);
            android.widget.Button button4 = (android.widget.Button) view7;
            if (button4 == null) {
                return;
            }
            g item4 = new g(constructLEIT, trackingProtectionProtectAgainstDpiFragment, dialog);
            ((android.view.View) button4).setOnClickListener((android.view.View.OnClickListener) item4);
            return;
        }
        int value8 = f.x3;
        android.view.View view8 = view.findViewById(value8);
        android.widget.TextView textView2 = (android.widget.TextView) view8;
        if (textView2 == null) {
            int value9 = f.C1;
            android.view.View view9 = view.findViewById(value9);
            android.widget.Button button5 = (android.widget.Button) view9;
            if (button5 == null) {
                return;
            }
            g item5 = new g(constructLEIT, trackingProtectionProtectAgainstDpiFragment, dialog);
            ((android.view.View) button5).setOnClickListener((android.view.View.OnClickListener) item5);
            return;
        }
        kotlin.jvm.internal.p.d((Object) textView2);
        textView2.setText((CharSequence) text);
        ((android.view.View) textView2).setVisibility(0);
        int value10 = f.C1;
        android.view.View view10 = view.findViewById(value10);
        android.widget.Button button6 = (android.widget.Button) view10;
        if (button6 == null) {
            return;
        }
        g item6 = new g(constructLEIT, trackingProtectionProtectAgainstDpiFragment, dialog);
        ((android.view.View) button6).setOnClickListener((android.view.View.OnClickListener) item6);
    }

    public static final void e(com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT, com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment, y4.b item, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) trackingProtectionProtectAgainstDpiFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) item, "$dialog");
        if (constructLEIT == null) {
            return;
        }
        String text = constructLEIT.getTrimmedText();
        if (text == null) {
            return;
        }
        Integer integer = o.m(text);
        if (integer == null) {
            return;
        }
        a0 item2 = com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment.D(trackingProtectionProtectAgainstDpiFragment);
        item2.n(integer);
        ((d) item).dismiss();
        android.view.View view2 = ((androidx.fragment.app.Fragment) trackingProtectionProtectAgainstDpiFragment).getView();
        if (view2 != null) {
            h item3 = new h(view2);
            int value = l.IB;
            b item4 = ((b) item3).r(value);
            h item5 = (h) item4;
            b item6 = ((b) item5).k(-1);
            h item7 = (h) item6;
            ((b) item7).y();
            return;
        }
    }

    public final void c(s item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$customView");
        String text = this.e;
        int value = this.i;
        com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment = this.j;
        k2.f item2 = new k2.f(text, value, trackingProtectionProtectAgainstDpiFragment);
        item.a((i) item2);
    }

    public Object invoke(Object object) {
        s item = (s) object;
        this.c(item);
        E item2 = E.a;
        return item2;
    }
}

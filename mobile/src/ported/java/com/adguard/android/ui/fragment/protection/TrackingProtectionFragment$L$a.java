package com.adguard.android.ui.fragment.protection;
import y4.d;
import e7.E;
import e.l;
import e.f;
import d2.n;
import d2.m;
import a5.b;
import N8.o;
import I2.b0;
import D4.s;
import D4.i;
import D1.h;

/** TrackingProtectionFragment.kt */
public final class TrackingProtectionFragment$L$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.TrackingProtectionFragment e;
    public final String i;

    public TrackingProtectionFragment$L$a(com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment, String text) {
        super(1);
        this.e = trackingProtectionFragment;
        this.i = text;
    }

    public static void a(com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT, com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment, y4.b item, android.view.View view) {
        com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$L$a.e(constructLEIT, trackingProtectionFragment, item, view);
    }

    public static void b(com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment, String text, android.view.View view, y4.b item) {
        com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$L$a.d(trackingProtectionFragment, text, view, item);
    }

    public static final void d(com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment, String text, android.view.View view, y4.b dialog) {
        kotlin.jvm.internal.p.g((Object) trackingProtectionFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) text, "$currentValue");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        int value = f.m9;
        android.view.View view2 = view.findViewById(value);
        android.widget.TextView textView = (android.widget.TextView) view2;
        if (textView == null) {
            int value2 = f.d6;
            android.view.View view3 = view.findViewById(value2);
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) view3;
            if (constructLEIT == null) {
                int value3 = f.C1;
                android.view.View view4 = view.findViewById(value3);
                android.widget.Button button = (android.widget.Button) view4;
                if (button == null) {
                    return;
                }
                n item = new n((com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) null, trackingProtectionFragment, dialog);
                ((android.view.View) button).setOnClickListener((android.view.View.OnClickListener) item);
                return;
            }
            constructLEIT.setText((CharSequence) text);
            int value4 = f.C1;
            android.view.View view5 = view.findViewById(value4);
            android.widget.Button button2 = (android.widget.Button) view5;
            if (button2 == null) {
                return;
            }
            n item2 = new n(constructLEIT, trackingProtectionFragment, dialog);
            ((android.view.View) button2).setOnClickListener((android.view.View.OnClickListener) item2);
            return;
        }
        android.content.Context context = ((android.view.View) textView).getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        int value5 = l.WB;
        h item3 = com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.H(trackingProtectionFragment);
        String text2 = item3.J();
        Object[] array = new Object[] {text2};
        if (value5 != 0) {
            Object[] array2 = java.util.Arrays.copyOf(array, 1);
            String text3 = context.getString(value5, array2);
            android.text.Spanned spanned = androidx.core.text.HtmlCompat.fromHtml(text3, 63);
            if (spanned == null) {
                textView.setText((CharSequence) null);
                android.text.method.MovementMethod movementMethod = android.text.method.LinkMovementMethod.getInstance();
                textView.setMovementMethod(movementMethod);
                int value6 = f.d6;
                android.view.View view6 = view.findViewById(value6);
                com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT2 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) view6;
                if (constructLEIT2 == null) {
                    int value7 = f.C1;
                    android.view.View view7 = view.findViewById(value7);
                    android.widget.Button button3 = (android.widget.Button) view7;
                    if (button3 == null) {
                        return;
                    }
                    n item4 = new n((com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) null, trackingProtectionFragment, dialog);
                    ((android.view.View) button3).setOnClickListener((android.view.View.OnClickListener) item4);
                    return;
                }
                constructLEIT2.setText((CharSequence) text);
                int value8 = f.C1;
                android.view.View view8 = view.findViewById(value8);
                android.widget.Button button4 = (android.widget.Button) view8;
                if (button4 == null) {
                    return;
                }
                n item5 = new n(constructLEIT2, trackingProtectionFragment, dialog);
                ((android.view.View) button4).setOnClickListener((android.view.View.OnClickListener) item5);
                return;
            }
            android.text.SpannableString spannableString = com.adguard.android.extension.CharSequenceExtensionsKt.a((CharSequence) spanned);
            textView.setText((CharSequence) spannableString);
            android.text.method.MovementMethod movementMethod2 = android.text.method.LinkMovementMethod.getInstance();
            textView.setMovementMethod(movementMethod2);
            int value9 = f.d6;
            android.view.View view9 = view.findViewById(value9);
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT3 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) view9;
            if (constructLEIT3 == null) {
                int value10 = f.C1;
                android.view.View view10 = view.findViewById(value10);
                android.widget.Button button5 = (android.widget.Button) view10;
                if (button5 == null) {
                    return;
                }
                n item6 = new n((com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) null, trackingProtectionFragment, dialog);
                ((android.view.View) button5).setOnClickListener((android.view.View.OnClickListener) item6);
                return;
            }
            constructLEIT3.setText((CharSequence) text);
            int value11 = f.C1;
            android.view.View view11 = view.findViewById(value11);
            android.widget.Button button6 = (android.widget.Button) view11;
            if (button6 == null) {
                return;
            }
            n item7 = new n(constructLEIT3, trackingProtectionFragment, dialog);
            ((android.view.View) button6).setOnClickListener((android.view.View.OnClickListener) item7);
            return;
        }
        if (0 == 0) {
            textView.setText((CharSequence) null);
            android.text.method.MovementMethod movementMethod3 = android.text.method.LinkMovementMethod.getInstance();
            textView.setMovementMethod(movementMethod3);
            int value12 = f.d6;
            android.view.View view12 = view.findViewById(value12);
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT4 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) view12;
            if (constructLEIT4 == null) {
                int value13 = f.C1;
                android.view.View view13 = view.findViewById(value13);
                android.widget.Button button7 = (android.widget.Button) view13;
                if (button7 == null) {
                    return;
                }
                n item8 = new n((com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) null, trackingProtectionFragment, dialog);
                ((android.view.View) button7).setOnClickListener((android.view.View.OnClickListener) item8);
                return;
            }
            constructLEIT4.setText((CharSequence) text);
            int value14 = f.C1;
            android.view.View view14 = view.findViewById(value14);
            android.widget.Button button8 = (android.widget.Button) view14;
            if (button8 == null) {
                return;
            }
            n item9 = new n(constructLEIT4, trackingProtectionFragment, dialog);
            ((android.view.View) button8).setOnClickListener((android.view.View.OnClickListener) item9);
            return;
        }
        android.text.SpannableString spannableString2 = com.adguard.android.extension.CharSequenceExtensionsKt.a((CharSequence) null);
        textView.setText((CharSequence) spannableString2);
        android.text.method.MovementMethod movementMethod4 = android.text.method.LinkMovementMethod.getInstance();
        textView.setMovementMethod(movementMethod4);
        int value15 = f.d6;
        android.view.View view15 = view.findViewById(value15);
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT5 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) view15;
        if (constructLEIT5 == null) {
            int value16 = f.C1;
            android.view.View view16 = view.findViewById(value16);
            android.widget.Button button9 = (android.widget.Button) view16;
            if (button9 == null) {
                return;
            }
            n item10 = new n((com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) null, trackingProtectionFragment, dialog);
            ((android.view.View) button9).setOnClickListener((android.view.View.OnClickListener) item10);
            return;
        }
        constructLEIT5.setText((CharSequence) text);
        int value17 = f.C1;
        android.view.View view17 = view.findViewById(value17);
        android.widget.Button button10 = (android.widget.Button) view17;
        if (button10 == null) {
            return;
        }
        n item11 = new n(constructLEIT5, trackingProtectionFragment, dialog);
        ((android.view.View) button10).setOnClickListener((android.view.View.OnClickListener) item11);
    }

    public static final void e(com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT, com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment, y4.b item, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) trackingProtectionFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) item, "$dialog");
        if (constructLEIT == null) {
            b0 item2 = com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.M(trackingProtectionFragment);
            item2.n((String) null);
            ((d) item).dismiss();
            android.view.View view2 = ((androidx.fragment.app.Fragment) trackingProtectionFragment).getView();
            if (view2 != null) {
                a5.h item3 = new a5.h(view2);
                int value = l.IB;
                b item4 = ((b) item3).r(value);
                a5.h item5 = (a5.h) item4;
                b item6 = ((b) item5).k(-1);
                a5.h item7 = (a5.h) item6;
                ((b) item7).y();
                return;
            }
            return;
        }
        String text = constructLEIT.getTrimmedText();
        if (text == null) {
            b0 item8 = com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.M(trackingProtectionFragment);
            item8.n((String) null);
            ((d) item).dismiss();
            android.view.View view3 = ((androidx.fragment.app.Fragment) trackingProtectionFragment).getView();
            if (view3 != null) {
                a5.h item9 = new a5.h(view3);
                int value2 = l.IB;
                b item10 = ((b) item9).r(value2);
                a5.h item11 = (a5.h) item10;
                b item12 = ((b) item11).k(-1);
                a5.h item13 = (a5.h) item12;
                ((b) item13).y();
                return;
            }
            return;
        }
        boolean flag = o.y((CharSequence) text);
        boolean flag2 = (flag ^ true);
        if (!flag2) {
            b0 item14 = com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.M(trackingProtectionFragment);
            item14.n((String) null);
            ((d) item).dismiss();
            android.view.View view4 = ((androidx.fragment.app.Fragment) trackingProtectionFragment).getView();
            if (view4 != null) {
                a5.h item15 = new a5.h(view4);
                int value3 = l.IB;
                b item16 = ((b) item15).r(value3);
                a5.h item17 = (a5.h) item16;
                b item18 = ((b) item17).k(-1);
                a5.h item19 = (a5.h) item18;
                ((b) item19).y();
                return;
            }
            return;
        }
        b0 item20 = com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.M(trackingProtectionFragment);
        item20.n(text);
        ((d) item).dismiss();
        android.view.View view5 = ((androidx.fragment.app.Fragment) trackingProtectionFragment).getView();
        if (view5 != null) {
            a5.h item21 = new a5.h(view5);
            int value4 = l.IB;
            b item22 = ((b) item21).r(value4);
            a5.h item23 = (a5.h) item22;
            b item24 = ((b) item23).k(-1);
            a5.h item25 = (a5.h) item24;
            ((b) item25).y();
            return;
        }
    }

    public final void c(s item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$customView");
        com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment = this.e;
        String text = this.i;
        m item2 = new m(trackingProtectionFragment, text);
        item.a((i) item2);
    }

    public Object invoke(Object object) {
        s item = (s) object;
        this.c(item);
        E item2 = E.a;
        return item2;
    }
}

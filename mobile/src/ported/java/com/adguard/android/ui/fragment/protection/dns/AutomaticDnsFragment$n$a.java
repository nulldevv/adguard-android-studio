package com.adguard.android.ui.fragment.protection.dns;
import y4.b;
import h2.e;
import f7.q;
import e7.E;
import e.f;
import W4.k;
import D4.s;
import D4.i;

/** AutomaticDnsFragment.kt */
public final class AutomaticDnsFragment$n$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final java.util.List i;
    public final java.util.List j;

    public AutomaticDnsFragment$n$a(kotlin.jvm.internal.G item, java.util.List list, java.util.List list2) {
        super(1);
        this.e = item;
        this.i = list;
        this.j = list2;
    }

    public static void a(kotlin.jvm.internal.G item, java.util.List list, java.util.List list2, android.view.View view, b item2) {
        com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$n$a.c(item, list, list2, view, item2);
    }

    public static final void c(kotlin.jvm.internal.G item, java.util.List list, java.util.List list2, android.view.View view, b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$input");
        kotlin.jvm.internal.p.g((Object) list, "$upstreams");
        kotlin.jvm.internal.p.g((Object) list2, "$defaultUpstreams");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = f.d6;
        android.view.View view2 = view.findViewById(value);
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) view2;
        if (constructLEIT == null) {
            item.e = null;
            return;
        }
        String text = q.u0((Iterable) list, (CharSequence) "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
        constructLEIT.setText((CharSequence) text);
        Object object = q.n0(list2);
        String text2 = (String) object;
        if (text2 == null) {
            constructLEIT.setInputType(0x20001);
            constructLEIT.setSingleLine(false);
            com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText = constructLEIT.getEditTextView();
            if (constructEditText == null) {
                item.e = constructLEIT;
                return;
            }
            k.g((android.widget.EditText) constructEditText, 0L, true, 1, (Object) null);
            item.e = constructLEIT;
            return;
        }
        constructLEIT.setHint((CharSequence) text2);
        constructLEIT.setInputType(0x20001);
        constructLEIT.setSingleLine(false);
        com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText2 = constructLEIT.getEditTextView();
        if (constructEditText2 == null) {
            item.e = constructLEIT;
            return;
        }
        k.g((android.widget.EditText) constructEditText2, 0L, true, 1, (Object) null);
        item.e = constructLEIT;
    }

    public final void b(s item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$customView");
        item.c(true);
        kotlin.jvm.internal.G item2 = this.e;
        java.util.List list = this.i;
        java.util.List list2 = this.j;
        e item3 = new e(item2, list, list2);
        item.a((i) item3);
    }

    public Object invoke(Object object) {
        s item = (s) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}

package com.adguard.android.ui.fragment;
import y4.b;
import g5.k;
import e7.E;
import e.l;
import e.f;
import P1.t0;
import P1.s0;
import D4.s;
import D4.i;
import D1.h;

/** HomeFragment.kt */
public final class HomeFragment$I$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final androidx.fragment.app.FragmentActivity e;
    public final com.adguard.android.ui.fragment.HomeFragment i;

    public HomeFragment$I$a$a(androidx.fragment.app.FragmentActivity fragmentActivity, com.adguard.android.ui.fragment.HomeFragment homeFragment) {
        super(1);
        this.e = fragmentActivity;
        this.i = homeFragment;
    }

    public static void a(androidx.fragment.app.FragmentActivity fragmentActivity, com.adguard.android.ui.fragment.HomeFragment homeFragment, android.view.View view, b item) {
        com.adguard.android.ui.fragment.HomeFragment$I$a$a.d(fragmentActivity, homeFragment, view, item);
    }

    public static void b(androidx.fragment.app.FragmentActivity fragmentActivity, com.adguard.android.ui.fragment.HomeFragment homeFragment, android.view.View view) {
        com.adguard.android.ui.fragment.HomeFragment$I$a$a.e(fragmentActivity, homeFragment, view);
    }

    public static final void d(androidx.fragment.app.FragmentActivity fragmentActivity, com.adguard.android.ui.fragment.HomeFragment homeFragment, android.view.View view, b item) {
        kotlin.jvm.internal.p.g((Object) fragmentActivity, "$activity");
        kotlin.jvm.internal.p.g((Object) homeFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        int value = f.V9;
        android.view.View view2 = view.findViewById(value);
        android.widget.TextView textView = (android.widget.TextView) view2;
        int value2 = l.ME;
        Object[] array = new Object[] {"showSupportScreen"};
        if (value2 != 0) {
            Object[] array2 = java.util.Arrays.copyOf(array, 1);
            String text = ((android.content.Context) fragmentActivity).getString(value2, array2);
            android.text.Spanned spanned = androidx.core.text.HtmlCompat.fromHtml(text, 63);
            textView.setText((CharSequence) spanned);
            t0 item2 = new t0(fragmentActivity, homeFragment);
            ((android.view.View) textView).setOnClickListener((android.view.View.OnClickListener) item2);
            return;
        }
        textView.setText((CharSequence) null);
        t0 item3 = new t0(fragmentActivity, homeFragment);
        ((android.view.View) textView).setOnClickListener((android.view.View.OnClickListener) item3);
    }

    public static final void e(androidx.fragment.app.FragmentActivity fragmentActivity, com.adguard.android.ui.fragment.HomeFragment homeFragment, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) fragmentActivity, "$activity");
        kotlin.jvm.internal.p.g((Object) homeFragment, "this$0");
        k item = k.a;
        h item2 = com.adguard.android.ui.fragment.HomeFragment.D(homeFragment);
        String text = item2.a();
        k.F(item, (android.content.Context) fragmentActivity, text, (android.view.View) null, false, 12, (Object) null);
    }

    public final void c(s item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$customView");
        androidx.fragment.app.FragmentActivity fragmentActivity = this.e;
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.i;
        s0 item2 = new s0(fragmentActivity, homeFragment);
        item.a((i) item2);
    }

    public Object invoke(Object object) {
        s item = (s) object;
        this.c(item);
        E item2 = E.a;
        return item2;
    }
}

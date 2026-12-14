package com.adguard.android.ui.fragment;
import y3.c;
import t7.o;
import e7.E;
import e.f;
import P1.Z;
import N4.e0$a;
import N4.P$b;

/** HomeFragment.kt */
public final class HomeFragment$m$a extends kotlin.jvm.internal.r implements o {
    public final String e;
    public final int i;
    public final com.adguard.android.ui.fragment.HomeFragment j;
    public final int k;
    public final int l;
    public final int m;
    public final kotlin.jvm.functions.Function1 n;
    public final com.adguard.android.model.Card o;

    public HomeFragment$m$a(String text, int value, com.adguard.android.ui.fragment.HomeFragment homeFragment, int value2, int value3, int value4, kotlin.jvm.functions.Function1 function1, com.adguard.android.model.Card card) {
        super(3);
        this.e = text;
        this.i = value;
        this.j = homeFragment;
        this.k = value2;
        this.l = value3;
        this.m = value4;
        this.n = function1;
        this.o = card;
    }

    public static void a(kotlin.jvm.functions.Function1 function1, com.adguard.android.model.Card card, android.view.View view) {
        com.adguard.android.ui.fragment.HomeFragment$m$a.c(function1, card, view);
    }

    public static final void c(kotlin.jvm.functions.Function1 function1, com.adguard.android.model.Card card, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) function1, "$openStories");
        kotlin.jvm.internal.p.g((Object) card, "$card");
        function1.invoke((Object) card);
    }

    public final void b(e0$a item, android.view.View view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        android.content.Context context = view.getContext();
        int value = f.B6;
        android.view.View view2 = view.findViewById(value);
        android.widget.TextView textView = (android.widget.TextView) view2;
        String text = this.e;
        textView.setText((CharSequence) text);
        kotlin.jvm.internal.p.d((Object) context);
        int value2 = this.i;
        int value3 = c.a(context, value2);
        textView.setTextColor(value3);
        int value4 = f.m9;
        android.view.View view3 = view.findViewById(value4);
        android.widget.TextView textView2 = (android.widget.TextView) view3;
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.j;
        int value5 = this.k;
        Object[] array = new Object[0];
        String text2 = com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) homeFragment, value5, array, (String) null, 4, (Object) null);
        textView2.setText((CharSequence) text2);
        int value6 = f.X5;
        android.view.View view4 = view.findViewById(value6);
        android.widget.ImageView imageView = (android.widget.ImageView) view4;
        int value7 = this.l;
        android.graphics.drawable.Drawable drawable = androidx.core.content.ContextCompat.getDrawable(context, value7);
        imageView.setImageDrawable(drawable);
        kotlin.jvm.functions.Function1 function1 = this.n;
        com.adguard.android.model.Card card = this.o;
        Z item3 = new Z(function1, card);
        view.setOnClickListener((android.view.View.OnClickListener) item3);
        android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int value8 = this.m;
        layoutParams.width = value8;
    }

    public Object invoke(Object object, Object object2, Object object3) {
        e0$a item = (e0$a) object;
        android.view.View view = (android.view.View) object2;
        P$b item2 = (P$b) object3;
        this.b(item, view, item2);
        E item3 = E.a;
        return item3;
    }
}

package com.adguard.android.ui.fragment.tv;

/** TvDialogAboutFragment.kt */
public final class TvDialogAboutFragment$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.TvDialogAboutFragment e;
    public final com.adguard.mobile.multikit.common.ui.view.AnimationView i;
    public final android.widget.TextView j;

    public TvDialogAboutFragment$c(com.adguard.android.ui.fragment.tv.TvDialogAboutFragment tvDialogAboutFragment, com.adguard.mobile.multikit.common.ui.view.AnimationView animationView, android.widget.TextView textView) {
        super(1);
        this.e = tvDialogAboutFragment;
        this.i = animationView;
        this.j = textView;
    }

    public final void a(String text) {
        com.adguard.android.ui.fragment.tv.TvDialogAboutFragment tvDialogAboutFragment = this.e;
        androidx.fragment.app.FragmentActivity fragmentActivity = ((androidx.fragment.app.Fragment) tvDialogAboutFragment).getActivity();
        if (fragmentActivity != null) {
            N5.e$a item = N5.e.a((android.content.Context) fragmentActivity);
            com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$c$a item2 = new com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$c$a();
            N5.e$a item3 = item.a((N5.i) item2);
            N5.e item4 = item3.build();
            com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = this.i;
            android.widget.TextView textView = this.j;
            if (text == null) {
                d4.a item5 = d4.a.a;
                kotlin.jvm.internal.p.c((Object) textView);
                d4.a.o(item5, (android.view.View) animationView, (android.view.View) textView, (B6.a) null, 4, (Object) null);
                return;
            }
            m8.r item6 = item4.b(text);
            android.text.Spanned spanned = item4.c(item6);
            textView.setText((CharSequence) spanned);
            d4.a item7 = d4.a.a;
            kotlin.jvm.internal.p.c((Object) textView);
            d4.a.o(item7, (android.view.View) animationView, (android.view.View) textView, (B6.a) null, 4, (Object) null);
            return;
        }
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.a(text);
        m6.E item = m6.E.a;
        return item;
    }
}

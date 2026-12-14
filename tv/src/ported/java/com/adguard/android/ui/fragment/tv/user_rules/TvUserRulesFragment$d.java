package com.adguard.android.ui.fragment.tv.user_rules;

/** TvUserRulesFragment.kt */
public final class TvUserRulesFragment$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment e;
    public final android.view.View i;

    public TvUserRulesFragment$d(com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment tvUserRulesFragment, android.view.View view) {
        super(1);
        this.e = tvUserRulesFragment;
        this.i = view;
    }

    public final void a(y4.b configurationHolder) {
        kotlin.jvm.internal.p.f((Object) configurationHolder, "configurationHolder");
        Object object = configurationHolder.a();
        b2.G$a item = (b2.G$a) object;
        if (item != null) {
            com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment tvUserRulesFragment = this.e;
            L3.o item2 = com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment.u(tvUserRulesFragment);
            if (item2 == null) {
                com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment tvUserRulesFragment2 = this.e;
                android.view.View view = this.i;
                L3.o item3 = com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment.B(tvUserRulesFragment2, view, configurationHolder);
                com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment.A(tvUserRulesFragment2, item3);
                java.util.List list = item.a();
                boolean flag = ((java.util.Collection) list).isEmpty();
                boolean flag2 = (flag ^ true);
                if (flag2 != true) {
                    com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment tvUserRulesFragment3 = this.e;
                    android.widget.Button button = com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment.t(tvUserRulesFragment3);
                    if (button == null) {
                        com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment tvUserRulesFragment4 = this.e;
                        android.widget.TextView textView = com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment.v(tvUserRulesFragment4);
                        if (textView != null) {
                            android.view.View view2 = this.i;
                            android.content.Context context = view2.getContext();
                            com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment tvUserRulesFragment5 = this.e;
                            int value = com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment.x(tvUserRulesFragment5, item);
                            String text = context.getString(value);
                            textView.setText((CharSequence) text);
                            return;
                        }
                        return;
                    }
                    T3.p.b((android.view.View) button, false, 1, (Object) null);
                    com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment tvUserRulesFragment6 = this.e;
                    android.widget.TextView textView2 = com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment.v(tvUserRulesFragment6);
                    if (textView2 != null) {
                        android.view.View view3 = this.i;
                        android.content.Context context2 = view3.getContext();
                        com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment tvUserRulesFragment7 = this.e;
                        int value2 = com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment.x(tvUserRulesFragment7, item);
                        String text2 = context2.getString(value2);
                        textView2.setText((CharSequence) text2);
                        return;
                    }
                    return;
                }
                com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment tvUserRulesFragment8 = this.e;
                android.widget.Button button2 = com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment.t(tvUserRulesFragment8);
                if (button2 == null) {
                    com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment tvUserRulesFragment9 = this.e;
                    android.widget.TextView textView3 = com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment.v(tvUserRulesFragment9);
                    if (textView3 != null) {
                        android.view.View view4 = this.i;
                        android.content.Context context3 = view4.getContext();
                        com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment tvUserRulesFragment10 = this.e;
                        int value3 = com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment.x(tvUserRulesFragment10, item);
                        String text3 = context3.getString(value3);
                        textView3.setText((CharSequence) text3);
                        return;
                    }
                    return;
                }
                T3.p.c((android.view.View) button2);
                com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment tvUserRulesFragment11 = this.e;
                android.widget.TextView textView4 = com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment.v(tvUserRulesFragment11);
                if (textView4 != null) {
                    android.view.View view5 = this.i;
                    android.content.Context context4 = view5.getContext();
                    com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment tvUserRulesFragment12 = this.e;
                    int value4 = com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment.x(tvUserRulesFragment12, item);
                    String text4 = context4.getString(value4);
                    textView4.setText((CharSequence) text4);
                    return;
                }
                return;
            }
            item2.a();
            return;
        }
    }

    public Object invoke(Object object) {
        y4.b item = (y4.b) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}

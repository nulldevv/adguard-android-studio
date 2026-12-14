package com.adguard.android.ui.fragment.protection;

/** UserRulesEditorFragment.kt */
public final class UserRulesEditorFragment$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.widget.ImageView e;
    public final com.adguard.android.ui.fragment.protection.UserRulesEditorFragment i;
    public final android.widget.TextView j;
    public final android.widget.TextView k;
    public final android.widget.ImageView l;
    public final android.view.View m;

    public UserRulesEditorFragment$c(android.widget.ImageView imageView, com.adguard.android.ui.fragment.protection.UserRulesEditorFragment userRulesEditorFragment, android.widget.TextView textView, android.widget.TextView textView2, android.widget.ImageView imageView2, android.view.View view) {
        super(1);
        this.e = imageView;
        this.i = userRulesEditorFragment;
        this.j = textView;
        this.k = textView2;
        this.l = imageView2;
        this.m = view;
    }

    public static void a(android.view.View view, X2.b$b item, android.view.View view2) {
        com.adguard.android.ui.fragment.protection.UserRulesEditorFragment$c.d(view, item, view2);
    }

    public static void b(com.adguard.android.ui.fragment.protection.UserRulesEditorFragment userRulesEditorFragment, X2.b$b item, android.view.View view) {
        com.adguard.android.ui.fragment.protection.UserRulesEditorFragment$c.e(userRulesEditorFragment, item, view);
    }

    public static final void d(android.view.View view, X2.b$b item, android.view.View view2) {
        kotlin.jvm.internal.p.g((Object) view, "$view");
        kotlin.jvm.internal.p.g((Object) item, "$config");
        g5.k item2 = g5.k.a;
        android.content.Context context = view.getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        String text = item.e();
        g5.k.F(item2, context, text, (android.view.View) null, false, 12, (Object) null);
    }

    public static final void e(com.adguard.android.ui.fragment.protection.UserRulesEditorFragment userRulesEditorFragment, X2.b$b item, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) userRulesEditorFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) item, "$config");
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = com.adguard.android.ui.fragment.protection.UserRulesEditorFragment.E(userRulesEditorFragment);
        if (constructLEIT == null) {
            return;
        }
        android.text.Editable editable = constructLEIT.getText();
        if (editable == null) {
            return;
        }
        String text = editable.toString();
        if (text == null) {
            return;
        }
        java.util.List list = x3.e.e((CharSequence) text, "\n", false, 2, (Object) null);
        if (list != null) {
            kotlin.jvm.functions.Function1 function1 = item.f();
            function1.invoke((Object) list);
            androidx.navigation.NavController navController = com.adguard.mobile.multikit.common.ui.extension.i.c((androidx.fragment.app.Fragment) userRulesEditorFragment);
            if (navController == null) {
                return;
            }
            navController.popBackStack();
            return;
        }
    }

    public final void c(X2.b$b config) {
        kotlin.jvm.internal.p.g((Object) config, "config");
        android.widget.ImageView imageView = this.e;
        if (imageView == null) {
            com.adguard.android.ui.fragment.protection.UserRulesEditorFragment userRulesEditorFragment = this.i;
            int value = config.d();
            String text = ((androidx.fragment.app.Fragment) userRulesEditorFragment).getString(value);
            kotlin.jvm.internal.p.f((Object) text, "getString(...)");
            android.widget.TextView textView = this.j;
            int value2 = config.d();
            textView.setText(value2);
            com.adguard.android.ui.fragment.protection.UserRulesEditorFragment userRulesEditorFragment2 = this.i;
            android.widget.TextView textView2 = com.adguard.android.ui.fragment.protection.UserRulesEditorFragment.D(userRulesEditorFragment2);
            if (textView2 != null) {
                textView2.setText((CharSequence) text);
                android.widget.TextView textView3 = this.k;
                int value3 = config.c();
                textView3.setText(value3);
                android.widget.ImageView imageView2 = this.l;
                android.view.View view = this.m;
                d2.t item = new d2.t(view, config);
                ((android.view.View) imageView2).setOnClickListener((android.view.View.OnClickListener) item);
                com.adguard.android.ui.fragment.protection.UserRulesEditorFragment userRulesEditorFragment3 = this.i;
                com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = com.adguard.android.ui.fragment.protection.UserRulesEditorFragment.E(userRulesEditorFragment3);
                if (constructLEIT == null) {
                    com.adguard.android.ui.fragment.protection.UserRulesEditorFragment userRulesEditorFragment4 = this.i;
                    android.widget.Button button = com.adguard.android.ui.fragment.protection.UserRulesEditorFragment.F(userRulesEditorFragment4);
                    if (button == null) {
                        return;
                    }
                    com.adguard.android.ui.fragment.protection.UserRulesEditorFragment userRulesEditorFragment5 = this.i;
                    d2.u item2 = new d2.u(userRulesEditorFragment5, config);
                    ((android.view.View) button).setOnClickListener((android.view.View.OnClickListener) item2);
                    return;
                }
                java.util.List list = config.a();
                String text2 = f7.q.u0((Iterable) list, (CharSequence) "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
                constructLEIT.setText((CharSequence) text2);
                com.adguard.android.ui.fragment.protection.UserRulesEditorFragment userRulesEditorFragment6 = this.i;
                android.widget.Button button2 = com.adguard.android.ui.fragment.protection.UserRulesEditorFragment.F(userRulesEditorFragment6);
                if (button2 == null) {
                    return;
                }
                com.adguard.android.ui.fragment.protection.UserRulesEditorFragment userRulesEditorFragment7 = this.i;
                d2.u item3 = new d2.u(userRulesEditorFragment7, config);
                ((android.view.View) button2).setOnClickListener((android.view.View.OnClickListener) item3);
                return;
            }
            android.widget.TextView textView4 = this.k;
            int value4 = config.c();
            textView4.setText(value4);
            android.widget.ImageView imageView3 = this.l;
            android.view.View view2 = this.m;
            d2.t item4 = new d2.t(view2, config);
            ((android.view.View) imageView3).setOnClickListener((android.view.View.OnClickListener) item4);
            com.adguard.android.ui.fragment.protection.UserRulesEditorFragment userRulesEditorFragment8 = this.i;
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT2 = com.adguard.android.ui.fragment.protection.UserRulesEditorFragment.E(userRulesEditorFragment8);
            if (constructLEIT2 == null) {
                com.adguard.android.ui.fragment.protection.UserRulesEditorFragment userRulesEditorFragment9 = this.i;
                android.widget.Button button3 = com.adguard.android.ui.fragment.protection.UserRulesEditorFragment.F(userRulesEditorFragment9);
                if (button3 == null) {
                    return;
                }
                com.adguard.android.ui.fragment.protection.UserRulesEditorFragment userRulesEditorFragment10 = this.i;
                d2.u item5 = new d2.u(userRulesEditorFragment10, config);
                ((android.view.View) button3).setOnClickListener((android.view.View.OnClickListener) item5);
                return;
            }
            java.util.List list2 = config.a();
            String text3 = f7.q.u0((Iterable) list2, (CharSequence) "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
            constructLEIT2.setText((CharSequence) text3);
            com.adguard.android.ui.fragment.protection.UserRulesEditorFragment userRulesEditorFragment11 = this.i;
            android.widget.Button button4 = com.adguard.android.ui.fragment.protection.UserRulesEditorFragment.F(userRulesEditorFragment11);
            if (button4 == null) {
                return;
            }
            com.adguard.android.ui.fragment.protection.UserRulesEditorFragment userRulesEditorFragment12 = this.i;
            d2.u item6 = new d2.u(userRulesEditorFragment12, config);
            ((android.view.View) button4).setOnClickListener((android.view.View.OnClickListener) item6);
            return;
        }
        X4.a item7 = config.b();
        X4.b.g(imageView, item7);
        com.adguard.android.ui.fragment.protection.UserRulesEditorFragment userRulesEditorFragment13 = this.i;
        int value5 = config.d();
        String text4 = ((androidx.fragment.app.Fragment) userRulesEditorFragment13).getString(value5);
        kotlin.jvm.internal.p.f((Object) text4, "getString(...)");
        android.widget.TextView textView5 = this.j;
        int value6 = config.d();
        textView5.setText(value6);
        com.adguard.android.ui.fragment.protection.UserRulesEditorFragment userRulesEditorFragment14 = this.i;
        android.widget.TextView textView6 = com.adguard.android.ui.fragment.protection.UserRulesEditorFragment.D(userRulesEditorFragment14);
        if (textView6 != null) {
            textView6.setText((CharSequence) text4);
            android.widget.TextView textView7 = this.k;
            int value7 = config.c();
            textView7.setText(value7);
            android.widget.ImageView imageView4 = this.l;
            android.view.View view3 = this.m;
            d2.t item8 = new d2.t(view3, config);
            ((android.view.View) imageView4).setOnClickListener((android.view.View.OnClickListener) item8);
            com.adguard.android.ui.fragment.protection.UserRulesEditorFragment userRulesEditorFragment15 = this.i;
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT3 = com.adguard.android.ui.fragment.protection.UserRulesEditorFragment.E(userRulesEditorFragment15);
            if (constructLEIT3 == null) {
                com.adguard.android.ui.fragment.protection.UserRulesEditorFragment userRulesEditorFragment16 = this.i;
                android.widget.Button button5 = com.adguard.android.ui.fragment.protection.UserRulesEditorFragment.F(userRulesEditorFragment16);
                if (button5 == null) {
                    return;
                }
                com.adguard.android.ui.fragment.protection.UserRulesEditorFragment userRulesEditorFragment17 = this.i;
                d2.u item9 = new d2.u(userRulesEditorFragment17, config);
                ((android.view.View) button5).setOnClickListener((android.view.View.OnClickListener) item9);
                return;
            }
            java.util.List list3 = config.a();
            String text5 = f7.q.u0((Iterable) list3, (CharSequence) "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
            constructLEIT3.setText((CharSequence) text5);
            com.adguard.android.ui.fragment.protection.UserRulesEditorFragment userRulesEditorFragment18 = this.i;
            android.widget.Button button6 = com.adguard.android.ui.fragment.protection.UserRulesEditorFragment.F(userRulesEditorFragment18);
            if (button6 == null) {
                return;
            }
            com.adguard.android.ui.fragment.protection.UserRulesEditorFragment userRulesEditorFragment19 = this.i;
            d2.u item10 = new d2.u(userRulesEditorFragment19, config);
            ((android.view.View) button6).setOnClickListener((android.view.View.OnClickListener) item10);
            return;
        }
        android.widget.TextView textView8 = this.k;
        int value8 = config.c();
        textView8.setText(value8);
        android.widget.ImageView imageView5 = this.l;
        android.view.View view4 = this.m;
        d2.t item11 = new d2.t(view4, config);
        ((android.view.View) imageView5).setOnClickListener((android.view.View.OnClickListener) item11);
        com.adguard.android.ui.fragment.protection.UserRulesEditorFragment userRulesEditorFragment20 = this.i;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT4 = com.adguard.android.ui.fragment.protection.UserRulesEditorFragment.E(userRulesEditorFragment20);
        if (constructLEIT4 == null) {
            com.adguard.android.ui.fragment.protection.UserRulesEditorFragment userRulesEditorFragment21 = this.i;
            android.widget.Button button7 = com.adguard.android.ui.fragment.protection.UserRulesEditorFragment.F(userRulesEditorFragment21);
            if (button7 == null) {
                return;
            }
            com.adguard.android.ui.fragment.protection.UserRulesEditorFragment userRulesEditorFragment22 = this.i;
            d2.u item12 = new d2.u(userRulesEditorFragment22, config);
            ((android.view.View) button7).setOnClickListener((android.view.View.OnClickListener) item12);
            return;
        }
        java.util.List list4 = config.a();
        String text6 = f7.q.u0((Iterable) list4, (CharSequence) "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
        constructLEIT4.setText((CharSequence) text6);
        com.adguard.android.ui.fragment.protection.UserRulesEditorFragment userRulesEditorFragment23 = this.i;
        android.widget.Button button8 = com.adguard.android.ui.fragment.protection.UserRulesEditorFragment.F(userRulesEditorFragment23);
        if (button8 == null) {
            return;
        }
        com.adguard.android.ui.fragment.protection.UserRulesEditorFragment userRulesEditorFragment24 = this.i;
        d2.u item13 = new d2.u(userRulesEditorFragment24, config);
        ((android.view.View) button8).setOnClickListener((android.view.View.OnClickListener) item13);
    }

    public Object invoke(Object object) {
        X2.b$b item = (X2.b$b) object;
        this.c(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}

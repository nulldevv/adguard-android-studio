package com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt */
public final class UserRulesFragment$A$f$a extends kotlin.jvm.internal.r implements t7.a {
    public final X2.c$d e;
    public final com.adguard.android.ui.fragment.protection.UserRulesFragment i;
    public final android.widget.ImageView j;

    public UserRulesFragment$A$f$a(X2.c$d item, com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment, android.widget.ImageView imageView) {
        super(0);
        this.e = item;
        this.i = userRulesFragment;
        this.j = imageView;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        X2.c$d item = this.e;
        java.util.List list = item.a();
        boolean flag = ((java.util.Collection) list).isEmpty();
        boolean flag2 = (flag ^ true);
        if (!flag2) {
            com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment = this.i;
            android.view.View view = ((androidx.fragment.app.Fragment) userRulesFragment).getView();
            if (view == null) {
                return;
            }
            com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment2 = this.i;
            com.adguard.android.ui.fragment.protection.UserRulesFragment.e0(userRulesFragment2, view);
            return;
        }
        com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment3 = this.i;
        X2.c$d item2 = this.e;
        android.widget.ImageView imageView = this.j;
        com.adguard.android.ui.fragment.protection.UserRulesFragment.a0(userRulesFragment3, item2, (android.view.View) imageView);
    }
}

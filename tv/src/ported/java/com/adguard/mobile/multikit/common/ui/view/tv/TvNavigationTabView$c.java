package com.adguard.mobile.multikit.common.ui.view.tv;

/** TvNavigationTabView.kt */
public final class TvNavigationTabView$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final androidx.navigation.NavController e;

    public TvNavigationTabView$c(androidx.navigation.NavController navController) {
        super(1);
        this.e = navController;
    }

    public final void a(int value) {
        androidx.navigation.NavController navController = this.e;
        navController.popBackStack();
        androidx.navigation.NavController navController2 = this.e;
        navController2.navigate(value);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        this.a(value);
        m6.E item = m6.E.a;
        return item;
    }
}

package com.adguard.mobile.multikit.common.ui.view.tv;

/** TvNavigationDrawerView.kt */
public final class TvNavigationDrawerView$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final androidx.navigation.NavDestination e;

    public TvNavigationDrawerView$d(androidx.navigation.NavDestination navDestination) {
        super(2);
        this.e = navDestination;
    }

    public final Boolean a(com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI, com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a value) {
        kotlin.jvm.internal.p.f((Object) constructITI, "<anonymous parameter 0>");
        kotlin.jvm.internal.p.f((Object) value, "value");
        Integer integer = value.a();
        androidx.navigation.NavDestination navDestination = this.e;
        int value2 = navDestination.getId();
        if (integer != null) {
            int value3 = integer.intValue();
            if (value3 != value2) {
                return Boolean.valueOf(false);
            }
            return Boolean.valueOf(true);
        }
        return Boolean.valueOf(false);
    }

    public Object invoke(Object object, Object object2) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) object;
        com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a item = (com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) object2;
        Boolean item2 = this.a(constructITI, item);
        return item2;
    }
}

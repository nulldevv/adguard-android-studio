package com.adguard.mobile.multikit.common.ui.extension;

/** TypedArrayExtensions.kt */
public final class o$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.mobile.multikit.common.ui.extension.o$a e;

    static {
        com.adguard.mobile.multikit.common.ui.extension.o$a item = new com.adguard.mobile.multikit.common.ui.extension.o$a();
        e = item;
    }

    public o$a() {
        super(1);
    }

    public final com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize a(int value) {
        com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize$Companion companion = com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize.Companion;
        x5.e item = x5.e$a.ofOrNull$default((x5.e$a) companion, value, (String) null, 2, (Object) null);
        com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize ellipsize = (com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize) item;
        if (ellipsize != null) {
            return ellipsize;
        }
        return com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize.None;
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize ellipsize = this.a(value);
        return ellipsize;
    }
}

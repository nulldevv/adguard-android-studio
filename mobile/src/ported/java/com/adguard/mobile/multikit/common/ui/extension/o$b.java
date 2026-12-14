package com.adguard.mobile.multikit.common.ui.extension;

/** TypedArrayExtensions.kt */
public final class o$b extends kotlin.jvm.internal.a implements kotlin.jvm.functions.Function1 {
    public o$b(Object object) {
        super(1, object, com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize$Companion.class, "ofOrNull", "ofOrNull(ILjava/lang/String;)Lcom/adguard/mobile/multikit/common/utils/Countable;", 0);
    }

    public final com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize a(int value) {
        Object object = this.e;
        com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize$Companion companion = (com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize$Companion) object;
        x5.e item = x5.e$a.ofOrNull$default((x5.e$a) companion, value, (String) null, 2, (Object) null);
        return (com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize) item;
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize ellipsize = this.a(value);
        return ellipsize;
    }
}

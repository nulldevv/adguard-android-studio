package com.adguard.mobile.multikit.common.utils;

/** CommonNativeJniLoader.kt */
public final class CommonNativeJniLoader$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.utils.CommonNativeJniLoader e;

    public CommonNativeJniLoader$a(com.adguard.mobile.multikit.common.utils.CommonNativeJniLoader commonNativeJniLoader) {
        super(1);
        this.e = commonNativeJniLoader;
    }

    public final void a(String errorMessage) {
        kotlin.jvm.internal.p.f((Object) errorMessage, "errorMessage");
        com.adguard.mobile.multikit.common.utils.CommonNativeJniLoader commonNativeJniLoader = this.e;
        F2.n item = com.adguard.mobile.multikit.common.utils.CommonNativeJniLoader.a(commonNativeJniLoader);
        com.adguard.mobile.multikit.common.utils.CommonNativeJniLoader$a$a item2 = new com.adguard.mobile.multikit.common.utils.CommonNativeJniLoader$a$a(errorMessage);
        item.b((B6.a) item2);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.a(text);
        m6.E item = m6.E.a;
        return item;
    }
}

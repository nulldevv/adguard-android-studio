package com.adguard.android.ui.fragment.preferences;

/** DeveloperToolsFragment.kt */
public final class DeveloperToolsFragment$s$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public DeveloperToolsFragment$s$a(Object object) {
        super(1, object, I2.s.class, "setLogLevel", "setLogLevel(Lcom/adguard/android/storage/LogLevel;)V", 0);
    }

    public final void b(com.adguard.android.storage.LogLevel p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        I2.s item = (I2.s) object;
        item.u(p0);
    }

    public Object invoke(Object object) {
        com.adguard.android.storage.LogLevel logLevel = (com.adguard.android.storage.LogLevel) object;
        this.b(logLevel);
        e7.E item = e7.E.a;
        return item;
    }
}

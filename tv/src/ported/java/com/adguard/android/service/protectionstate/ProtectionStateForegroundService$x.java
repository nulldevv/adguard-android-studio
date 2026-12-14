package com.adguard.android.service.protectionstate;

/** DI.kt */
public final class ProtectionStateForegroundService$x extends kotlin.jvm.internal.r implements B6.a {
    public final String e;

    public ProtectionStateForegroundService$x(String text) {
        super(0);
        this.e = text;
    }

    public final Object invoke() {
        y2.d item = y2.d.a;
        Class type = p2.M.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        String text = this.e;
        return item.f((Object) kClass, text);
    }
}

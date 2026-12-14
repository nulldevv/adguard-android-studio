package com.adguard.kit.integration;

/** Listener.kt */
public final class a$d extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.kit.integration.a e;
    public final byte i;

    public a$d(com.adguard.kit.integration.a item, byte value) {
        super(0);
        this.e = item;
        this.i = value;
    }

    public final android.os.Bundle invokeTyped() {
        F2.n item = com.adguard.kit.integration.a.o0();
        item.info("Request \'provide bundle synchronously\' is starting to process...");
        com.adguard.kit.integration.a item2 = this.e;
        kotlin.jvm.functions.Function1 function1 = com.adguard.kit.integration.a.r0(item2);
        byte value = this.i;
        Byte item3 = Byte.valueOf(value);
        Object object = function1.invoke((Object) item3);
        android.os.Bundle bundle = (android.os.Bundle) object;
        F2.n item4 = com.adguard.kit.integration.a.o0();
        item4.info("Request processing if finished");
        return bundle;
    }

    public Object invoke() {
        android.os.Bundle bundle = this.invokeTyped();
        return bundle;
    }
}

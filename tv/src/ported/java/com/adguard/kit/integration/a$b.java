package com.adguard.kit.integration;

/** Listener.kt */
public final class a$b extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.kit.integration.a e;
    public final byte i;
    public final android.os.Bundle j;

    public a$b(com.adguard.kit.integration.a item, byte value, android.os.Bundle bundle) {
        super(0);
        this.e = item;
        this.i = value;
        this.j = bundle;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        F2.n item = com.adguard.kit.integration.a.o0();
        item.info("Request \'react to received bundle\' is starting to process...");
        com.adguard.kit.integration.a item2 = this.e;
        kotlin.jvm.functions.Function2 function2 = com.adguard.kit.integration.a.p0(item2);
        byte value = this.i;
        Byte item3 = Byte.valueOf(value);
        android.os.Bundle bundle = this.j;
        function2.invoke((Object) item3, (Object) bundle);
        F2.n item4 = com.adguard.kit.integration.a.o0();
        item4.info("Request processing is finished");
    }
}

package com.adguard.kit.integration;

/** Listener.kt */
public final class a$c extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.kit.integration.a e;
    public final byte i;

    public a$c(com.adguard.kit.integration.a item, byte value) {
        super(0);
        this.e = item;
        this.i = value;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        F2.n item = com.adguard.kit.integration.a.o0();
        item.info("Request \'react to query data changed\' is starting to process...");
        com.adguard.kit.integration.a item2 = this.e;
        kotlin.jvm.functions.Function1 function1 = com.adguard.kit.integration.a.q0(item2);
        byte value = this.i;
        Byte item3 = Byte.valueOf(value);
        function1.invoke((Object) item3);
        F2.n item4 = com.adguard.kit.integration.a.o0();
        item4.info("Request processing is finished");
    }
}

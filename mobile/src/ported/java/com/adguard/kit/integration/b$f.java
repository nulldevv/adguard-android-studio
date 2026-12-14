package com.adguard.kit.integration;

/** MegazordConnection.kt */
public final class b$f extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.kit.integration.b e;

    public b$f(com.adguard.kit.integration.b item) {
        super(0);
        this.e = item;
    }

    public final C5.b a() {
        C3.a item = com.adguard.kit.integration.b.e();
        item.info("Request \'provide actual megazord synchronously\' is starting to process...");
        com.adguard.kit.integration.b item2 = this.e;
        com.adguard.kit.integration.Megazord megazord = com.adguard.kit.integration.b.g(item2);
        return new C5.b((Object) megazord);
    }

    public Object invoke() {
        C5.b item = this.a();
        return item;
    }
}

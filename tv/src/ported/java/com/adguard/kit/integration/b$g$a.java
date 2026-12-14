package com.adguard.kit.integration;

/** MegazordConnection.kt */
public final class b$g$a extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.kit.integration.b e;

    public b$g$a(com.adguard.kit.integration.b item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.kit.integration.b item = this.e;
        Boolean item2 = com.adguard.kit.integration.b.a(item);
        Boolean item3 = Boolean.TRUE;
        boolean flag = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
        if (flag) {
            return;
        }
        F2.a item4 = com.adguard.kit.integration.b.e();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Can\'t bind a connection to Megazord, it won\'t be provided, result: ");
        stringBuilder.append((Object) item2);
        String text = stringBuilder.toString();
        item4.error(text);
        com.adguard.kit.integration.b item5 = this.e;
        p2.e item6 = com.adguard.kit.integration.b.c(item5);
        com.adguard.kit.integration.b$a item7 = new com.adguard.kit.integration.b$a();
        Class type = com.adguard.kit.integration.b$a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        item6.b((Object) kClass, (Object) item7);
    }
}

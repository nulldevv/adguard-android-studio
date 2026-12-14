package com.adguard.kit.integration;

/** MegazordConnection.kt */
public final class b$g$a extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.kit.integration.b e;

    public b$g$a(com.adguard.kit.integration.b item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.kit.integration.b item = this.e;
        Boolean item2 = com.adguard.kit.integration.b.a(item);
        Boolean item3 = Boolean.TRUE;
        boolean flag = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
        if (flag) {
            return;
        }
        C3.a item4 = com.adguard.kit.integration.b.e();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Can\'t bind a connection to Megazord, it won\'t be provided, result: ");
        stringBuilder.append((Object) item2);
        String text = stringBuilder.toString();
        item4.error(text);
        com.adguard.kit.integration.b item5 = this.e;
        m3.e item6 = com.adguard.kit.integration.b.c(item5);
        com.adguard.kit.integration.b$a item7 = new com.adguard.kit.integration.b$a();
        Class type = com.adguard.kit.integration.b$a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        item6.a((Object) kClass, (Object) item7);
    }
}

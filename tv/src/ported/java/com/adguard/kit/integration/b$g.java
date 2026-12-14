package com.adguard.kit.integration;

/** MegazordConnection.kt */
public final class b$g extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.kit.integration.b e;

    public b$g(com.adguard.kit.integration.b item) {
        super(0);
        this.e = item;
    }

    public final y4.b a() {
        F2.a item = com.adguard.kit.integration.b.e();
        item.info("Request \'provide Megazord synchronously\' is starting to process...");
        com.adguard.kit.integration.b item2 = this.e;
        com.adguard.kit.integration.Megazord megazord = com.adguard.kit.integration.b.h(item2);
        if (megazord == null) {
            F2.a item3 = com.adguard.kit.integration.b.e();
            item3.info("Actual Megazord hasn\'t been found, let\'s try to connect to it");
            com.adguard.kit.integration.b item4 = this.e;
            p2.e item5 = com.adguard.kit.integration.b.c(item4);
            Class type = com.adguard.kit.integration.b$c.class;
            kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
            item5.e((Object) kClass);
            com.adguard.kit.integration.b item6 = this.e;
            p2.e item7 = com.adguard.kit.integration.b.c(item6);
            Class type2 = com.adguard.kit.integration.b$a.class;
            kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
            item7.e((Object) kClass2);
            com.adguard.kit.integration.b item8 = this.e;
            com.adguard.kit.integration.b$g$a item9 = new com.adguard.kit.integration.b$g$a(item8);
            com.adguard.kit.integration.b item10 = this.e;
            p2.e item11 = com.adguard.kit.integration.b.c(item10);
            com.adguard.kit.integration.b item12 = this.e;
            p2.O item13 = com.adguard.kit.integration.b.b(item12);
            kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type);
            kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type2);
            kotlin.reflect.KClass[] array = new kotlin.reflect.KClass[2];
            array[0] = kClass3;
            array[1] = kClass4;
            Object object = p2.g.b(item11, item13, 5000L, array, (String) null, true, false, (kotlin.jvm.functions.Function1) null, (B6.a) item9, 208, (Object) null);
            boolean flag = object instanceof com.adguard.kit.integration.b$c;
            if (!flag) {
                F2.a item14 = com.adguard.kit.integration.b.e();
                item14.error("Can\'t get Megazord, it won\'t be provided");
                return new y4.b((Object) null, 1, (kotlin.jvm.internal.h) null);
            }
            F2.a item15 = com.adguard.kit.integration.b.e();
            item15.info("Actual Megazord received after it has been connected");
            com.adguard.kit.integration.b$c item16 = (com.adguard.kit.integration.b$c) object;
            com.adguard.kit.integration.Megazord megazord2 = item16.a();
            return new y4.b((Object) megazord2);
        }
        F2.a item17 = com.adguard.kit.integration.b.e();
        item17.info("Actual Megazord found");
        return new y4.b((Object) megazord);
    }

    public Object invoke() {
        y4.b item = this.a();
        return item;
    }
}

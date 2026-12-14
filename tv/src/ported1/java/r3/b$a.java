package r3;

/** PreferencesAdapter.kt */
public final class b$a {
    private b$a() {}

    public static t4.e a(r3.b item, h3.c key, t4.e$a companion) {
        kotlin.jvm.internal.p.f((Object) key, "key");
        kotlin.jvm.internal.p.f((Object) companion, "companion");
        r3.b$a$a item2 = new r3.b$a$a(companion);
        return item.i(key, (t4.e) null, (kotlin.jvm.functions.Function1) item2);
    }

    public static h3.a b(r3.b item, h3.c key, kotlin.jvm.functions.Function1 converter) {
        kotlin.jvm.internal.p.f((Object) key, "key");
        kotlin.jvm.internal.p.f((Object) converter, "converter");
        boolean flag = item.b(key);
        if (flag) {
            kotlin.jvm.internal.F item2 = new kotlin.jvm.internal.F();
            r3.b$a$c item3 = new r3.b$a$c(item2, converter);
            t4.e item4 = item.i(key, (t4.e) null, (kotlin.jvm.functions.Function1) item3);
            if (item4 == null) {
                Object object = item2.e;
                Integer integer = (Integer) object;
                if (integer == null) {
                    h3.a$a item5 = h3.a$a.a;
                    return item5;
                }
                int value = ((Number) integer).intValue();
                Integer integer2 = Integer.valueOf(value);
                h3.a$c item6 = new h3.a$c((Object) integer2);
                return item6;
            }
            h3.a$b item7 = new h3.a$b((Object) item4);
            return item7;
        }
        h3.a$a item8 = h3.a$a.a;
        return item8;
    }

    public static h3.a c(r3.b item, h3.c key, t4.e$a companion) {
        kotlin.jvm.internal.p.f((Object) key, "key");
        kotlin.jvm.internal.p.f((Object) companion, "companion");
        r3.b$a$b item2 = new r3.b$a$b(companion);
        return item.m(key, (kotlin.jvm.functions.Function1) item2);
    }
}

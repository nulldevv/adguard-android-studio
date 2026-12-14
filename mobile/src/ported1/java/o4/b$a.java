package o4;

/** PreferencesAdapter.kt */
public final class b$a {
    private b$a() {}

    public static x5.e a(o4.b item, e4.c key, x5.e$a companion) {
        kotlin.jvm.internal.p.g((Object) key, "key");
        kotlin.jvm.internal.p.g((Object) companion, "companion");
        o4.b$a$a item2 = new o4.b$a$a(companion);
        return item.r(key, (x5.e) null, (kotlin.jvm.functions.Function1) item2);
    }

    public static e4.a b(o4.b item, e4.c key, kotlin.jvm.functions.Function1 converter) {
        kotlin.jvm.internal.p.g((Object) key, "key");
        kotlin.jvm.internal.p.g((Object) converter, "converter");
        boolean flag = item.l(key);
        if (flag) {
            kotlin.jvm.internal.G item2 = new kotlin.jvm.internal.G();
            o4.b$a$c item3 = new o4.b$a$c(item2, converter);
            x5.e item4 = item.r(key, (x5.e) null, (kotlin.jvm.functions.Function1) item3);
            if (item4 == null) {
                Object object = item2.e;
                Integer integer = (Integer) object;
                if (integer == null) {
                    e4.a$a item5 = e4.a$a.a;
                    return item5;
                }
                int value = ((Number) integer).intValue();
                Integer integer2 = Integer.valueOf(value);
                e4.a$c item6 = new e4.a$c((Object) integer2);
                return item6;
            }
            e4.a$b item7 = new e4.a$b((Object) item4);
            return item7;
        }
        e4.a$a item8 = e4.a$a.a;
        return item8;
    }

    public static e4.a c(o4.b item, e4.c key, x5.e$a companion) {
        kotlin.jvm.internal.p.g((Object) key, "key");
        kotlin.jvm.internal.p.g((Object) companion, "companion");
        o4.b$a$b item2 = new o4.b$a$b(companion);
        return item.k(key, (kotlin.jvm.functions.Function1) item2);
    }
}

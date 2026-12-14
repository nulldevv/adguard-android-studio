package Q6;

/** JavaToKotlinClassMapper.kt */
public final class d {
    public static final Q6.d a;

    static {
        Q6.d item = new Q6.d();
        a = item;
    }

    public d() {}

    public static R6.e f(Q6.d item, q7.c item2, O6.h item3, Integer integer, int value, Object object) {
        int value2 = (value & 4);
        if (value2 == 0) {
            return item.e(item2, item3, integer);
        }
        return item.e(item2, item3, (Integer) null);
    }

    public final R6.e a(R6.e mutable) {
        kotlin.jvm.internal.p.f((Object) mutable, "mutable");
        q7.d item = u7.f.m((R6.m) mutable);
        Q6.c item2 = Q6.c.a;
        q7.c item3 = item2.o(item);
        if (item3 == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Given class ");
            stringBuilder.append((Object) mutable);
            stringBuilder.append(" is not a ");
            stringBuilder.append("mutable");
            stringBuilder.append(" collection");
            String text = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        O6.h item4 = y7.c.j((R6.m) mutable);
        R6.e item5 = item4.o(item3);
        kotlin.jvm.internal.p.e((Object) item5, "getBuiltInClassByFqName(...)");
        return item5;
    }

    public final R6.e b(R6.e readOnly) {
        kotlin.jvm.internal.p.f((Object) readOnly, "readOnly");
        q7.d item = u7.f.m((R6.m) readOnly);
        Q6.c item2 = Q6.c.a;
        q7.c item3 = item2.p(item);
        if (item3 == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Given class ");
            stringBuilder.append((Object) readOnly);
            stringBuilder.append(" is not a ");
            stringBuilder.append("read-only");
            stringBuilder.append(" collection");
            String text = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        O6.h item4 = y7.c.j((R6.m) readOnly);
        R6.e item5 = item4.o(item3);
        kotlin.jvm.internal.p.e((Object) item5, "getBuiltInClassByFqName(...)");
        return item5;
    }

    public final boolean c(R6.e mutable) {
        kotlin.jvm.internal.p.f((Object) mutable, "mutable");
        Q6.c item = Q6.c.a;
        q7.d item2 = u7.f.m((R6.m) mutable);
        return item.k(item2);
    }

    public final boolean d(R6.e readOnly) {
        kotlin.jvm.internal.p.f((Object) readOnly, "readOnly");
        Q6.c item = Q6.c.a;
        q7.d item2 = u7.f.m((R6.m) readOnly);
        return item.l(item2);
    }

    public final R6.e e(q7.c fqName, O6.h builtIns, Integer integer) {
        kotlin.jvm.internal.p.f((Object) fqName, "fqName");
        kotlin.jvm.internal.p.f((Object) builtIns, "builtIns");
        if (integer == null) {
            Q6.c item = Q6.c.a;
            q7.b item2 = item.m(fqName);
            if (item2 == null) {
                return null;
            }
            q7.c item3 = item2.b();
            R6.e item4 = builtIns.o(item3);
            return item4;
        }
        Q6.c item5 = Q6.c.a;
        q7.c item6 = item5.h();
        boolean flag = kotlin.jvm.internal.p.a((Object) fqName, (Object) item6);
        if (!flag) {
            Q6.c item7 = Q6.c.a;
            q7.b item8 = item7.m(fqName);
            if (item8 == null) {
                return null;
            }
            q7.c item9 = item8.b();
            R6.e item10 = builtIns.o(item9);
            return item10;
        }
        int value = integer.intValue();
        q7.b item11 = O6.k.a(value);
        if (item11 == null) {
            return null;
        }
        q7.c item12 = item11.b();
        R6.e item13 = builtIns.o(item12);
        return item13;
    }

    public final java.util.Collection g(q7.c fqName, O6.h builtIns) {
        kotlin.jvm.internal.p.f((Object) fqName, "fqName");
        kotlin.jvm.internal.p.f((Object) builtIns, "builtIns");
        R6.e item = Q6.d.f(this, fqName, builtIns, (Integer) null, 4, (Object) null);
        if (item != null) {
            Q6.c item2 = Q6.c.a;
            q7.d item3 = y7.c.m((R6.m) item);
            q7.c item4 = item2.p(item3);
            if (item4 != null) {
                R6.e item5 = builtIns.o(item4);
                kotlin.jvm.internal.p.e((Object) item5, "getBuiltInClassByFqName(...)");
                R6.e[] array = new R6.e[2];
                array[0] = item;
                array[1] = item5;
                java.util.List list = n6.q.p((Object[]) array);
                return list;
            }
            java.util.Set set = n6.V.c((Object) item);
            return set;
        }
        java.util.Set set2 = n6.V.d();
        return set2;
    }
}

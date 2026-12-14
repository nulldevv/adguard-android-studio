package I7;

/** JavaToKotlinClassMapper.kt */
public final class d {
    public static final I7.d a;

    static {
        I7.d item = new I7.d();
        a = item;
    }

    public d() {}

    public static J7.e f(I7.d item, i8.c item2, G7.h item3, Integer integer, int value, Object object) {
        int value2 = (value & 4);
        if (value2 == 0) {
            return item.e(item2, item3, integer);
        }
        return item.e(item2, item3, (Integer) null);
    }

    public final J7.e a(J7.e mutable) {
        kotlin.jvm.internal.p.g((Object) mutable, "mutable");
        i8.d item = m8.f.m((J7.m) mutable);
        I7.c item2 = I7.c.a;
        i8.c item3 = item2.o(item);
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
        G7.h item4 = q8.c.j((J7.m) mutable);
        J7.e item5 = item4.o(item3);
        kotlin.jvm.internal.p.f((Object) item5, "getBuiltInClassByFqName(...)");
        return item5;
    }

    public final J7.e b(J7.e readOnly) {
        kotlin.jvm.internal.p.g((Object) readOnly, "readOnly");
        i8.d item = m8.f.m((J7.m) readOnly);
        I7.c item2 = I7.c.a;
        i8.c item3 = item2.p(item);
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
        G7.h item4 = q8.c.j((J7.m) readOnly);
        J7.e item5 = item4.o(item3);
        kotlin.jvm.internal.p.f((Object) item5, "getBuiltInClassByFqName(...)");
        return item5;
    }

    public final boolean c(J7.e mutable) {
        kotlin.jvm.internal.p.g((Object) mutable, "mutable");
        I7.c item = I7.c.a;
        i8.d item2 = m8.f.m((J7.m) mutable);
        return item.k(item2);
    }

    public final boolean d(J7.e readOnly) {
        kotlin.jvm.internal.p.g((Object) readOnly, "readOnly");
        I7.c item = I7.c.a;
        i8.d item2 = m8.f.m((J7.m) readOnly);
        return item.l(item2);
    }

    public final J7.e e(i8.c fqName, G7.h builtIns, Integer integer) {
        kotlin.jvm.internal.p.g((Object) fqName, "fqName");
        kotlin.jvm.internal.p.g((Object) builtIns, "builtIns");
        if (integer == null) {
            I7.c item = I7.c.a;
            i8.b item2 = item.m(fqName);
            if (item2 == null) {
                return null;
            }
            i8.c item3 = item2.b();
            J7.e item4 = builtIns.o(item3);
            return item4;
        }
        I7.c item5 = I7.c.a;
        i8.c item6 = item5.h();
        boolean flag = kotlin.jvm.internal.p.b((Object) fqName, (Object) item6);
        if (!flag) {
            I7.c item7 = I7.c.a;
            i8.b item8 = item7.m(fqName);
            if (item8 == null) {
                return null;
            }
            i8.c item9 = item8.b();
            J7.e item10 = builtIns.o(item9);
            return item10;
        }
        int value = integer.intValue();
        i8.b item11 = G7.k.a(value);
        if (item11 == null) {
            return null;
        }
        i8.c item12 = item11.b();
        J7.e item13 = builtIns.o(item12);
        return item13;
    }

    public final java.util.Collection g(i8.c fqName, G7.h builtIns) {
        kotlin.jvm.internal.p.g((Object) fqName, "fqName");
        kotlin.jvm.internal.p.g((Object) builtIns, "builtIns");
        J7.e item = I7.d.f(this, fqName, builtIns, (Integer) null, 4, (Object) null);
        if (item != null) {
            I7.c item2 = I7.c.a;
            i8.d item3 = q8.c.m((J7.m) item);
            i8.c item4 = item2.p(item3);
            if (item4 != null) {
                J7.e item5 = builtIns.o(item4);
                kotlin.jvm.internal.p.f((Object) item5, "getBuiltInClassByFqName(...)");
                J7.e[] array = new J7.e[2];
                array[0] = item;
                array[1] = item5;
                java.util.List list = f7.q.p((Object[]) array);
                return list;
            }
            java.util.Set set = f7.V.c((Object) item);
            return set;
        }
        java.util.Set set2 = f7.V.d();
        return set2;
    }
}

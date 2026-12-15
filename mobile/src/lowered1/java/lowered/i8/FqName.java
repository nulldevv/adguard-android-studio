package lowered.i8;

/** FqName.java (i8.c) */
public final class FqName {
    /** Li8/c; */
    public static Object c;
    /** Li8/d; */
    public Object a;
    /** Li8/c; */
    public transient Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.i8.FqName.$allocate();
        o1 = "";
        ((api.i8.FqName) o0).$init(o1);
        api.i8.FqName.c = o0;
        return;
    }

    /** <init>(Li8/d;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 2;
                    api.i8.FqName.a(i0);
                case 2:
                    ((api.java.lang.Object) self).$init();
                    ((api.i8.FqName) self).a = arg1;
                    return;
            }
        }
    }

    /** <init>(Li8/d;Li8/c;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 3;
                    api.i8.FqName.a(i0);
                case 2:
                    ((api.java.lang.Object) self).$init();
                    ((api.i8.FqName) self).a = arg1;
                    ((api.i8.FqName) self).b = arg2;
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    api.i8.FqName.a(i0);
                case 2:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.i8.FqNameUnsafe.$allocate();
                    ((api.i8.FqNameUnsafe) o0).$init(arg1, self);
                    ((api.i8.FqName) self).a = o0;
                    return;
            }
        }
    }

    /** a(I)V */
    public static void a(int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA0 = null;
        int i1 = 0, i2 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    switch (arg1) {
                        case 4: block = 2; continue;
                        case 5: block = 2; continue;
                        case 6: block = 2; continue;
                        case 7: block = 2; continue;
                        case 8: block = 1; continue;
                        case 9: block = 2; continue;
                        case 10: block = 2; continue;
                        case 11: block = 2; continue;
                    }
                case 1:
                    o0 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 3; continue;
                case 2:
                    o0 = "@NotNull method %s.%s must not return null";
                case 3:
                    i1 = 2;
                    switch (arg1) {
                        case 4: block = 5; continue;
                        case 5: block = 5; continue;
                        case 6: block = 5; continue;
                        case 7: block = 5; continue;
                        case 8: block = 4; continue;
                        case 9: block = 5; continue;
                        case 10: block = 5; continue;
                        case 11: block = 5; continue;
                    }
                case 4:
                    i2 = 3;
                    block = 6; continue;
                case 5:
                    i2 = i1;
                case 6:
                    o2 = new api.java.lang.Object[i2];
                    o3 = "kotlin/reflect/jvm/internal/impl/name/FqName";
                    o4 = "shortName";
                    i5 = 0;
                    o5 = null;
                    switch (arg1) {
                        case 1: block = 13; continue;
                        case 2: block = 13; continue;
                        case 3: block = 13; continue;
                        case 4: block = 12; continue;
                        case 5: block = 12; continue;
                        case 6: block = 12; continue;
                        case 7: block = 12; continue;
                        case 8: block = 11; continue;
                        case 9: block = 12; continue;
                        case 10: block = 12; continue;
                        case 11: block = 12; continue;
                        case 12: block = 10; continue;
                        case 13: block = 9; continue;
                        case 14: block = 8; continue;
                    }
                case 7:
                    o6 = "names";
                    ((Object[]) o2)[i5] = o6;
                    block = 14; continue;
                case 8:
                    ((Object[]) o2)[i5] = o4;
                    block = 14; continue;
                case 9:
                    o6 = "other";
                    ((Object[]) o2)[i5] = o6;
                    block = 14; continue;
                case 10:
                    o6 = "segment";
                    ((Object[]) o2)[i5] = o6;
                    block = 14; continue;
                case 11:
                    o6 = "name";
                    ((Object[]) o2)[i5] = o6;
                    block = 14; continue;
                case 12:
                    ((Object[]) o2)[i5] = o3;
                    block = 14; continue;
                case 13:
                    o6 = "fqName";
                    ((Object[]) o2)[i5] = o6;
                case 14:
                    i5 = 1;
                    switch (arg1) {
                        case 4: block = 21; continue;
                        case 5: block = 20; continue;
                        case 6: block = 19; continue;
                        case 7: block = 19; continue;
                        case 8: block = 15; continue;
                        case 9: block = 18; continue;
                        case 10: block = 17; continue;
                        case 11: block = 16; continue;
                    }
                case 15:
                    ((Object[]) o2)[i5] = o3;
                    block = 22; continue;
                case 16:
                    o3 = "pathSegments";
                    ((Object[]) o2)[i5] = o3;
                    block = 22; continue;
                case 17:
                    o3 = "shortNameOrSpecial";
                    ((Object[]) o2)[i5] = o3;
                    block = 22; continue;
                case 18:
                    ((Object[]) o2)[i5] = o4;
                    block = 22; continue;
                case 19:
                    o3 = "parent";
                    ((Object[]) o2)[i5] = o3;
                    block = 22; continue;
                case 20:
                    o3 = "toUnsafe";
                    ((Object[]) o2)[i5] = o3;
                    block = 22; continue;
                case 21:
                    o3 = "asString";
                    ((Object[]) o2)[i5] = o3;
                case 22:
                    switch (arg1) {
                        case 1: block = 27; continue;
                        case 2: block = 27; continue;
                        case 3: block = 27; continue;
                        case 4: block = 28; continue;
                        case 5: block = 28; continue;
                        case 6: block = 28; continue;
                        case 7: block = 28; continue;
                        case 8: block = 26; continue;
                        case 9: block = 28; continue;
                        case 10: block = 28; continue;
                        case 11: block = 28; continue;
                        case 12: block = 25; continue;
                        case 13: block = 25; continue;
                        case 14: block = 24; continue;
                    }
                case 23:
                    o3 = "fromSegments";
                    ((Object[]) o2)[i1] = o3;
                    block = 28; continue;
                case 24:
                    o3 = "topLevel";
                    ((Object[]) o2)[i1] = o3;
                    block = 28; continue;
                case 25:
                    o3 = "startsWith";
                    ((Object[]) o2)[i1] = o3;
                    block = 28; continue;
                case 26:
                    o3 = "child";
                    ((Object[]) o2)[i1] = o3;
                    block = 28; continue;
                case 27:
                    o3 = "<init>";
                    ((Object[]) o2)[i1] = o3;
                case 28:
                    o0 = api.java.lang.String.format(o0, o2);
                    switch (arg1) {
                        case 4: block = 30; continue;
                        case 5: block = 30; continue;
                        case 6: block = 30; continue;
                        case 7: block = 30; continue;
                        case 8: block = 29; continue;
                        case 9: block = 30; continue;
                        case 10: block = 30; continue;
                        case 11: block = 30; continue;
                    }
                case 29:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o0);
                    block = 31; continue;
                case 30:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o0);
                case 31:
                    throw (Throwable) oA0;
            }
        }
    }

    /** k(Li8/f;)Li8/c; */
    public static Object k(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 14;
                    api.i8.FqName.a(i0);
                case 2:
                    o0 = api.i8.FqName.$allocate();
                    arg1 = api.i8.FqNameUnsafe.m(arg1);
                    ((api.i8.FqName) o0).$init$2(arg1);
                    return o0;
            }
        }
    }

    /** b()Ljava/lang/String; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i8.FqName) self).a;
                    o0 = ((api.i8.FqNameUnsafe) o0).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 4;
                    api.i8.FqName.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** c(Li8/f;)Li8/c; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 8;
                    api.i8.FqName.a(i0);
                case 2:
                    o0 = api.i8.FqName.$allocate();
                    o1 = ((api.i8.FqName) self).a;
                    arg1 = ((api.i8.FqNameUnsafe) o1).c(arg1);
                    ((api.i8.FqName) o0).$init(arg1, self);
                    return o0;
            }
        }
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.i8.FqName) self).a;
        i0 = ((api.i8.FqNameUnsafe) o0).e();
        return i0;
    }

    /** e()Li8/c; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i8.FqName) self).b;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i1 = 6;
                    api.i8.FqName.a(i1);
                case 3:
                    return o0;
                case 4:
                    i0 = ((api.i8.FqName) self).d();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    o0 = api.i8.FqName.$allocate();
                    o1 = ((api.i8.FqName) self).a;
                    o1 = ((api.i8.FqNameUnsafe) o1).g();
                    ((api.i8.FqName) o0).$init$2(o1);
                    ((api.i8.FqName) self).b = o0;
                    return o0;
                case 6:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "root";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.i8.FqName ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.i8.FqName.class);
                    o1 = ((api.i8.FqName) self).a;
                    arg1 = ((api.i8.FqName) arg1).a;
                    iA1 = ((api.i8.FqNameUnsafe) o1).$equals(arg1);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    return i0;
            }
        }
    }

    /** f()Ljava/util/List; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i8.FqName) self).a;
                    o0 = ((api.i8.FqNameUnsafe) o0).h();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 11;
                    api.i8.FqName.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** g()Li8/f; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i8.FqName) self).a;
                    o0 = ((api.i8.FqNameUnsafe) o0).i();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 9;
                    api.i8.FqName.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** h()Li8/f; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i8.FqName) self).a;
                    o0 = ((api.i8.FqNameUnsafe) o0).j();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 10;
                    api.i8.FqName.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.i8.FqName) self).a;
        i0 = ((api.i8.FqNameUnsafe) o0).$hashCode();
        return i0;
    }

    /** i(Li8/f;)Z */
    public static int i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 12;
                    api.i8.FqName.a(i0);
                case 2:
                    o0 = ((api.i8.FqName) self).a;
                    iA1 = ((api.i8.FqNameUnsafe) o0).k(arg1);
                    return iA1;
            }
        }
    }

    /** j()Li8/d; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i8.FqName) self).a;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 5;
                    api.i8.FqName.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.i8.FqName) self).a;
        o0 = ((api.i8.FqNameUnsafe) o0).$toString();
        return o0;
    }
}

package lowered.q7;

/** FqNameUnsafe.java (q7.d) */
public final class FqNameUnsafe {
    /** Lq7/f; */
    public static Object e;
    /** Ljava/util/regex/Pattern; */
    public static Object f;
    /** Lkotlin/jvm/functions/Function1; */
    public static Object g;
    public String a;
    /** Lq7/c; */
    public transient Object b;
    /** Lq7/d; */
    public transient Object c;
    /** Lq7/f; */
    public transient Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "<root>";
        o0 = api.q7.Name.m(o0);
        api.q7.FqNameUnsafe.e = o0;
        o0 = "\\.";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.q7.FqNameUnsafe.f = o0;
        o0 = api.q7.FqNameUnsafe$a.$allocate();
        ((api.q7.FqNameUnsafe$a) o0).$init();
        api.q7.FqNameUnsafe.g = o0;
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 2;
                    api.q7.FqNameUnsafe.a(i0);
                case 2:
                    ((api.java.lang.Object) self).$init();
                    ((api.q7.FqNameUnsafe) self).a = arg1;
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/String;Lq7/c;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.q7.FqNameUnsafe.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.q7.FqNameUnsafe.a(i0);
                case 4:
                    ((api.java.lang.Object) self).$init();
                    ((api.q7.FqNameUnsafe) self).a = arg1;
                    ((api.q7.FqNameUnsafe) self).b = arg2;
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/String;Lq7/d;Lq7/f;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 3;
                    api.q7.FqNameUnsafe.a(i0);
                case 2:
                    ((api.java.lang.Object) self).$init();
                    ((api.q7.FqNameUnsafe) self).a = arg1;
                    ((api.q7.FqNameUnsafe) self).c = arg2;
                    ((api.q7.FqNameUnsafe) self).d = arg3;
                    return;
            }
        }
    }

    /** a(I)V */
    public static void a(int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, oA0 = null;
        int i1 = 0, i2 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    switch (arg1) {
                        case 4: block = 2; continue;
                        case 5: block = 2; continue;
                        case 6: block = 2; continue;
                        case 7: block = 2; continue;
                        case 8: block = 2; continue;
                        case 9: block = 1; continue;
                        case 10: block = 2; continue;
                        case 11: block = 2; continue;
                        case 12: block = 2; continue;
                        case 13: block = 2; continue;
                        case 14: block = 2; continue;
                        case 15: block = 1; continue;
                        case 16: block = 1; continue;
                        case 17: block = 1; continue;
                        case 18: block = 2; continue;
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
                        case 8: block = 5; continue;
                        case 9: block = 4; continue;
                        case 10: block = 5; continue;
                        case 11: block = 5; continue;
                        case 12: block = 5; continue;
                        case 13: block = 5; continue;
                        case 14: block = 5; continue;
                        case 15: block = 4; continue;
                        case 16: block = 4; continue;
                        case 17: block = 4; continue;
                        case 18: block = 5; continue;
                    }
                case 4:
                    i2 = 3;
                    block = 6; continue;
                case 5:
                    i2 = i1;
                case 6:
                    o2 = new api.java.lang.Object[i2];
                    o3 = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
                    o4 = "shortName";
                    i5 = 0;
                    o5 = null;
                    i6 = 1;
                    if (arg1 == i6) { block = 14; continue; }
                case 7:
                    switch (arg1) {
                        case 4: block = 13; continue;
                        case 5: block = 13; continue;
                        case 6: block = 13; continue;
                        case 7: block = 13; continue;
                        case 8: block = 13; continue;
                        case 9: block = 12; continue;
                        case 10: block = 13; continue;
                        case 11: block = 13; continue;
                        case 12: block = 13; continue;
                        case 13: block = 13; continue;
                        case 14: block = 13; continue;
                        case 15: block = 11; continue;
                        case 16: block = 10; continue;
                        case 17: block = 9; continue;
                        case 18: block = 13; continue;
                    }
                case 8:
                    o7 = "fqName";
                    ((Object[]) o2)[i5] = o7;
                    block = 15; continue;
                case 9:
                    ((Object[]) o2)[i5] = o4;
                    block = 15; continue;
                case 10:
                    o7 = "other";
                    ((Object[]) o2)[i5] = o7;
                    block = 15; continue;
                case 11:
                    o7 = "segment";
                    ((Object[]) o2)[i5] = o7;
                    block = 15; continue;
                case 12:
                    o7 = "name";
                    ((Object[]) o2)[i5] = o7;
                    block = 15; continue;
                case 13:
                    ((Object[]) o2)[i5] = o3;
                    block = 15; continue;
                case 14:
                    o7 = "safe";
                    ((Object[]) o2)[i5] = o7;
                case 15:
                    switch (arg1) {
                        case 4: block = 23; continue;
                        case 5: block = 22; continue;
                        case 6: block = 22; continue;
                        case 7: block = 21; continue;
                        case 8: block = 21; continue;
                        case 9: block = 16; continue;
                        case 10: block = 20; continue;
                        case 11: block = 20; continue;
                        case 12: block = 19; continue;
                        case 13: block = 19; continue;
                        case 14: block = 18; continue;
                        case 15: block = 16; continue;
                        case 16: block = 16; continue;
                        case 17: block = 16; continue;
                        case 18: block = 17; continue;
                    }
                case 16:
                    ((Object[]) o2)[i6] = o3;
                    block = 24; continue;
                case 17:
                    o3 = "toString";
                    ((Object[]) o2)[i6] = o3;
                    block = 24; continue;
                case 18:
                    o3 = "pathSegments";
                    ((Object[]) o2)[i6] = o3;
                    block = 24; continue;
                case 19:
                    o3 = "shortNameOrSpecial";
                    ((Object[]) o2)[i6] = o3;
                    block = 24; continue;
                case 20:
                    ((Object[]) o2)[i6] = o4;
                    block = 24; continue;
                case 21:
                    o3 = "parent";
                    ((Object[]) o2)[i6] = o3;
                    block = 24; continue;
                case 22:
                    o3 = "toSafe";
                    ((Object[]) o2)[i6] = o3;
                    block = 24; continue;
                case 23:
                    o3 = "asString";
                    ((Object[]) o2)[i6] = o3;
                case 24:
                    switch (arg1) {
                        case 4: block = 29; continue;
                        case 5: block = 29; continue;
                        case 6: block = 29; continue;
                        case 7: block = 29; continue;
                        case 8: block = 29; continue;
                        case 9: block = 28; continue;
                        case 10: block = 29; continue;
                        case 11: block = 29; continue;
                        case 12: block = 29; continue;
                        case 13: block = 29; continue;
                        case 14: block = 29; continue;
                        case 15: block = 27; continue;
                        case 16: block = 27; continue;
                        case 17: block = 26; continue;
                        case 18: block = 29; continue;
                    }
                case 25:
                    o3 = "<init>";
                    ((Object[]) o2)[i1] = o3;
                    block = 29; continue;
                case 26:
                    o3 = "topLevel";
                    ((Object[]) o2)[i1] = o3;
                    block = 29; continue;
                case 27:
                    o3 = "startsWith";
                    ((Object[]) o2)[i1] = o3;
                    block = 29; continue;
                case 28:
                    o3 = "child";
                    ((Object[]) o2)[i1] = o3;
                case 29:
                    o0 = api.java.lang.String.format(o0, o2);
                    switch (arg1) {
                        case 4: block = 31; continue;
                        case 5: block = 31; continue;
                        case 6: block = 31; continue;
                        case 7: block = 31; continue;
                        case 8: block = 31; continue;
                        case 9: block = 30; continue;
                        case 10: block = 31; continue;
                        case 11: block = 31; continue;
                        case 12: block = 31; continue;
                        case 13: block = 31; continue;
                        case 14: block = 31; continue;
                        case 15: block = 30; continue;
                        case 16: block = 30; continue;
                        case 17: block = 30; continue;
                        case 18: block = 31; continue;
                    }
                case 30:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o0);
                    block = 32; continue;
                case 31:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o0);
                case 32:
                    throw (Throwable) oA0;
            }
        }
    }

    /** m(Lq7/f;)Lq7/d; */
    public static Object m(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 17;
                    api.q7.FqNameUnsafe.a(i0);
                case 2:
                    o0 = api.q7.FqNameUnsafe.$allocate();
                    o1 = ((api.q7.Name) arg1).e();
                    o2 = api.q7.FqName.c;
                    o2 = ((api.q7.FqName) o2).j();
                    ((api.q7.FqNameUnsafe) o0).$init(o1, o2, arg1);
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
                    o0 = ((api.q7.FqNameUnsafe) self).a;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 4;
                    api.q7.FqNameUnsafe.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** c(Lq7/f;)Lq7/d; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 9;
                    api.q7.FqNameUnsafe.a(i0);
                case 2:
                    i0 = ((api.q7.FqNameUnsafe) self).e();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.q7.Name) arg1).e();
                    block = 5; continue;
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.q7.FqNameUnsafe) self).a;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ".";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.q7.Name) arg1).e();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                case 5:
                    o1 = api.q7.FqNameUnsafe.$allocate();
                    ((api.q7.FqNameUnsafe) o1).$init(o0, self, arg1);
                    return o1;
            }
        }
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q7.FqNameUnsafe) self).a;
                    i1 = 46;
                    i0 = ((api.java.lang.String) o0).lastIndexOf(i1);
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.q7.FqNameUnsafe) self).a;
                    i2 = i0 + 1;
                    o1 = ((api.java.lang.String) o1).substring(i2);
                    o1 = api.q7.Name.i(o1);
                    ((api.q7.FqNameUnsafe) self).d = o1;
                    o1 = api.q7.FqNameUnsafe.$allocate();
                    o2 = ((api.q7.FqNameUnsafe) self).a;
                    i3 = 0;
                    o3 = null;
                    o0 = ((api.java.lang.String) o2).substring(i3, i0);
                    ((api.q7.FqNameUnsafe) o1).$init(o0);
                    ((api.q7.FqNameUnsafe) self).c = o1;
                    block = 3; continue;
                case 2:
                    o0 = ((api.q7.FqNameUnsafe) self).a;
                    o0 = api.q7.Name.i(o0);
                    ((api.q7.FqNameUnsafe) self).d = o0;
                    o0 = api.q7.FqName.c;
                    o0 = ((api.q7.FqName) o0).j();
                    ((api.q7.FqNameUnsafe) self).c = o0;
                case 3:
                    return;
            }
        }
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.q7.FqNameUnsafe) self).a;
        i0 = ((api.java.lang.String) o0).isEmpty();
        return i0;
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
                    i1 = (arg1 instanceof api.q7.FqNameUnsafe ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.q7.FqNameUnsafe.class);
                    o1 = ((api.q7.FqNameUnsafe) self).a;
                    arg1 = ((api.q7.FqNameUnsafe) arg1).a;
                    iA1 = ((api.java.lang.String) o1).$equals(arg1);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    return i0;
            }
        }
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q7.FqNameUnsafe) self).b;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.q7.FqNameUnsafe) self).b();
                    i1 = 60;
                    i0 = ((api.java.lang.String) o0).indexOf(i1);
                    if (i0 >= 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** g()Lq7/d; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q7.FqNameUnsafe) self).c;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i1 = 7;
                    api.q7.FqNameUnsafe.a(i1);
                case 3:
                    return o0;
                case 4:
                    i0 = ((api.q7.FqNameUnsafe) self).e();
                    if (i0 != 0) { block = 8; continue; }
                case 5:
                    ((api.q7.FqNameUnsafe) self).d();
                    o0 = ((api.q7.FqNameUnsafe) self).c;
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    i1 = 8;
                    api.q7.FqNameUnsafe.a(i1);
                case 7:
                    return o0;
                case 8:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "root";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** h()Ljava/util/List; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.q7.FqNameUnsafe) self).e();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.Collections.emptyList();
                    block = 3; continue;
                case 2:
                    o0 = api.q7.FqNameUnsafe.f;
                    o1 = ((api.q7.FqNameUnsafe) self).a;
                    o0 = ((api.java.util.regex.Pattern) o0).split(o1);
                    o1 = api.q7.FqNameUnsafe.g;
                    o0 = api.n6.i.e0(o0, o1);
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    i1 = 14;
                    api.q7.FqNameUnsafe.a(i1);
                case 5:
                    return o0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.q7.FqNameUnsafe) self).a;
        i0 = ((api.java.lang.String) o0).$hashCode();
        return i0;
    }

    /** i()Lq7/f; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q7.FqNameUnsafe) self).d;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i1 = 10;
                    api.q7.FqNameUnsafe.a(i1);
                case 3:
                    return o0;
                case 4:
                    i0 = ((api.q7.FqNameUnsafe) self).e();
                    if (i0 != 0) { block = 8; continue; }
                case 5:
                    ((api.q7.FqNameUnsafe) self).d();
                    o0 = ((api.q7.FqNameUnsafe) self).d;
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    i1 = 11;
                    api.q7.FqNameUnsafe.a(i1);
                case 7:
                    return o0;
                case 8:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "root";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** j()Lq7/f; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.q7.FqNameUnsafe) self).e();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = api.q7.FqNameUnsafe.e;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i1 = 12;
                    api.q7.FqNameUnsafe.a(i1);
                case 3:
                    return o0;
                case 4:
                    o0 = ((api.q7.FqNameUnsafe) self).i();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    i1 = 13;
                    api.q7.FqNameUnsafe.a(i1);
                case 6:
                    return o0;
            }
        }
    }

    /** k(Lq7/f;)Z */
    public static int k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 15;
                    api.q7.FqNameUnsafe.a(i0);
                case 2:
                    i0 = ((api.q7.FqNameUnsafe) self).e();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o0 = ((api.q7.FqNameUnsafe) self).a;
                    i2 = 46;
                    i0 = ((api.java.lang.String) o0).indexOf(i2);
                    arg1 = ((api.q7.Name) arg1).e();
                    o2 = ((api.q7.FqNameUnsafe) self).a;
                    i3 = -1;
                    if (i0 != i3) { block = 6; continue; }
                case 5:
                    i0 = ((api.java.lang.String) o2).length();
                    i3 = ((api.java.lang.String) arg1).length();
                    i0 = api.java.lang.Math.max(i0, i3);
                case 6:
                    iA1 = ((api.java.lang.String) o2).regionMatches(i1, arg1, i1, i0);
                    return iA1;
            }
        }
    }

    /** l()Lq7/c; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q7.FqNameUnsafe) self).b;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i1 = 5;
                    api.q7.FqNameUnsafe.a(i1);
                case 3:
                    return o0;
                case 4:
                    o0 = api.q7.FqName.$allocate();
                    ((api.q7.FqName) o0).$init$2(self);
                    ((api.q7.FqNameUnsafe) self).b = o0;
                    return o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.q7.FqNameUnsafe) self).e();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.q7.FqNameUnsafe.e;
                    o0 = ((api.q7.Name) o0).e();
                    block = 3; continue;
                case 2:
                    o0 = ((api.q7.FqNameUnsafe) self).a;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    i1 = 18;
                    api.q7.FqNameUnsafe.a(i1);
                case 5:
                    return o0;
            }
        }
    }
}

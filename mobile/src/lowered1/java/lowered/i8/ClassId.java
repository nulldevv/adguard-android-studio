package lowered.i8;

/** ClassId.java (i8.b) */
public final class ClassId {
    /** Li8/c; */
    public Object a;
    /** Li8/c; */
    public Object b;
    public boolean c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Li8/c;Li8/c;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    api.i8.ClassId.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 2;
                    api.i8.ClassId.a(i0);
                case 4:
                    ((api.java.lang.Object) self).$init();
                    ((api.i8.ClassId) self).a = arg1;
                    ((api.i8.ClassId) self).b = arg2;
                    ((api.i8.ClassId) self).c = arg3;
                    return;
            }
        }
    }

    /** <init>(Li8/c;Li8/f;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 3;
                    api.i8.ClassId.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 4;
                    api.i8.ClassId.a(i0);
                case 4:
                    arg2 = api.i8.FqName.k(arg2);
                    i0 = 0;
                    o0 = null;
                    ((api.i8.ClassId) self).$init(arg1, arg2, i0);
                    return;
            }
        }
    }

    /** a(I)V */
    public static void a(int arg1) throws Throwable {
        Object o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 9;
                    i1 = 7;
                    i2 = 6;
                    i3 = 5;
                    if (arg1 == i3) { block = 6; continue; }
                case 1:
                    if (arg1 == i2) { block = 6; continue; }
                case 2:
                    if (arg1 == i1) { block = 6; continue; }
                case 3:
                    if (arg1 == i0) { block = 6; continue; }
                case 4:
                    switch (arg1) {
                        case 13: block = 6; continue;
                        case 14: block = 6; continue;
                        case 15: block = 6; continue;
                        case 16: block = 6; continue;
                    }
                case 5:
                    o4 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 7; continue;
                case 6:
                    o4 = "@NotNull method %s.%s must not return null";
                case 7:
                    i5 = 2;
                    if (arg1 == i3) { block = 13; continue; }
                case 8:
                    if (arg1 == i2) { block = 13; continue; }
                case 9:
                    if (arg1 == i1) { block = 13; continue; }
                case 10:
                    if (arg1 == i0) { block = 13; continue; }
                case 11:
                    switch (arg1) {
                        case 13: block = 13; continue;
                        case 14: block = 13; continue;
                        case 15: block = 13; continue;
                        case 16: block = 13; continue;
                    }
                case 12:
                    i6 = 3;
                    block = 14; continue;
                case 13:
                    i6 = i5;
                case 14:
                    o6 = new api.java.lang.Object[i6];
                    o7 = "kotlin/reflect/jvm/internal/impl/name/ClassId";
                    i8 = 0;
                    o8 = null;
                    switch (arg1) {
                        case 1: block = 22; continue;
                        case 2: block = 21; continue;
                        case 3: block = 22; continue;
                        case 4: block = 20; continue;
                        case 5: block = 19; continue;
                        case 6: block = 19; continue;
                        case 7: block = 19; continue;
                        case 8: block = 18; continue;
                        case 9: block = 19; continue;
                        case 10: block = 17; continue;
                        case 11: block = 16; continue;
                        case 12: block = 16; continue;
                        case 13: block = 19; continue;
                        case 14: block = 19; continue;
                        case 15: block = 19; continue;
                        case 16: block = 19; continue;
                    }
                case 15:
                    o9 = "topLevelFqName";
                    ((Object[]) o6)[i8] = o9;
                    block = 23; continue;
                case 16:
                    o9 = "string";
                    ((Object[]) o6)[i8] = o9;
                    block = 23; continue;
                case 17:
                    o9 = "segment";
                    ((Object[]) o6)[i8] = o9;
                    block = 23; continue;
                case 18:
                    o9 = "name";
                    ((Object[]) o6)[i8] = o9;
                    block = 23; continue;
                case 19:
                    ((Object[]) o6)[i8] = o7;
                    block = 23; continue;
                case 20:
                    o9 = "topLevelName";
                    ((Object[]) o6)[i8] = o9;
                    block = 23; continue;
                case 21:
                    o9 = "relativeClassName";
                    ((Object[]) o6)[i8] = o9;
                    block = 23; continue;
                case 22:
                    o9 = "packageFqName";
                    ((Object[]) o6)[i8] = o9;
                case 23:
                    i8 = 1;
                    if (arg1 == i3) { block = 34; continue; }
                case 24:
                    if (arg1 == i2) { block = 33; continue; }
                case 25:
                    if (arg1 == i1) { block = 32; continue; }
                case 26:
                    if (arg1 == i0) { block = 31; continue; }
                case 27:
                    switch (arg1) {
                        case 13: block = 30; continue;
                        case 14: block = 30; continue;
                        case 15: block = 29; continue;
                        case 16: block = 29; continue;
                    }
                case 28:
                    ((Object[]) o6)[i8] = o7;
                    block = 35; continue;
                case 29:
                    o7 = "asFqNameString";
                    ((Object[]) o6)[i8] = o7;
                    block = 35; continue;
                case 30:
                    o7 = "asString";
                    ((Object[]) o6)[i8] = o7;
                    block = 35; continue;
                case 31:
                    o7 = "asSingleFqName";
                    ((Object[]) o6)[i8] = o7;
                    block = 35; continue;
                case 32:
                    o7 = "getShortClassName";
                    ((Object[]) o6)[i8] = o7;
                    block = 35; continue;
                case 33:
                    o7 = "getRelativeClassName";
                    ((Object[]) o6)[i8] = o7;
                    block = 35; continue;
                case 34:
                    o7 = "getPackageFqName";
                    ((Object[]) o6)[i8] = o7;
                case 35:
                    switch (arg1) {
                        case 1: block = 40; continue;
                        case 2: block = 40; continue;
                        case 3: block = 40; continue;
                        case 4: block = 40; continue;
                        case 5: block = 41; continue;
                        case 6: block = 41; continue;
                        case 7: block = 41; continue;
                        case 8: block = 39; continue;
                        case 9: block = 41; continue;
                        case 10: block = 38; continue;
                        case 11: block = 37; continue;
                        case 12: block = 37; continue;
                        case 13: block = 41; continue;
                        case 14: block = 41; continue;
                        case 15: block = 41; continue;
                        case 16: block = 41; continue;
                    }
                case 36:
                    o7 = "topLevel";
                    ((Object[]) o6)[i5] = o7;
                    block = 41; continue;
                case 37:
                    o7 = "fromString";
                    ((Object[]) o6)[i5] = o7;
                    block = 41; continue;
                case 38:
                    o7 = "startsWith";
                    ((Object[]) o6)[i5] = o7;
                    block = 41; continue;
                case 39:
                    o7 = "createNestedClassId";
                    ((Object[]) o6)[i5] = o7;
                    block = 41; continue;
                case 40:
                    o7 = "<init>";
                    ((Object[]) o6)[i5] = o7;
                case 41:
                    o4 = api.java.lang.String.format(o4, o6);
                    if (arg1 == i3) { block = 47; continue; }
                case 42:
                    if (arg1 == i2) { block = 47; continue; }
                case 43:
                    if (arg1 == i1) { block = 47; continue; }
                case 44:
                    if (arg1 == i0) { block = 47; continue; }
                case 45:
                    switch (arg1) {
                        case 13: block = 47; continue;
                        case 14: block = 47; continue;
                        case 15: block = 47; continue;
                        case 16: block = 47; continue;
                    }
                case 46:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o4);
                    block = 48; continue;
                case 47:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o4);
                case 48:
                    throw (Throwable) oA0;
            }
        }
    }

    /** e(Ljava/lang/String;)Li8/b; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 11;
                    api.i8.ClassId.a(i0);
                case 2:
                    i0 = 0;
                    o0 = null;
                    arg1 = api.i8.ClassId.f(arg1, i0);
                    return arg1;
            }
        }
    }

    /** f(Ljava/lang/String;Z)Li8/b; */
    public static Object f(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 12;
                    api.i8.ClassId.a(i0);
                case 2:
                    o0 = "/";
                    i0 = ((api.java.lang.String) arg1).lastIndexOf(o0);
                    i1 = -1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    o0 = "";
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                    o1 = ((api.java.lang.String) arg1).substring(i1, i0);
                    i2 = 47;
                    i3 = 46;
                    o1 = ((api.java.lang.String) o1).replace(i2, i3);
                    i0 = i0 + 1;
                    arg1 = ((api.java.lang.String) arg1).substring(i0);
                    o0 = o1;
                case 5:
                    o1 = api.i8.ClassId.$allocate();
                    o2 = api.i8.FqName.$allocate();
                    ((api.i8.FqName) o2).$init(o0);
                    o0 = api.i8.FqName.$allocate();
                    ((api.i8.FqName) o0).$init(arg1);
                    ((api.i8.ClassId) o1).$init(o2, o0, arg2);
                    return o1;
            }
        }
    }

    /** m(Li8/c;)Li8/b; */
    public static Object m(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.i8.ClassId.a(i0);
                case 2:
                    o0 = api.i8.ClassId.$allocate();
                    o1 = ((api.i8.FqName) arg1).e();
                    arg1 = ((api.i8.FqName) arg1).g();
                    ((api.i8.ClassId) o0).$init(o1, arg1);
                    return o0;
            }
        }
    }

    /** b()Li8/c; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i8.ClassId) self).a;
                    i0 = ((api.i8.FqName) o0).d();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.i8.ClassId) self).b;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i1 = 9;
                    api.i8.ClassId.a(i1);
                case 3:
                    return o0;
                case 4:
                    o0 = api.i8.FqName.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ((api.i8.ClassId) self).a;
                    o2 = ((api.i8.FqName) o2).b();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ".";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.i8.ClassId) self).b;
                    o2 = ((api.i8.FqName) o2).b();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.i8.FqName) o0).$init(o1);
                    return o0;
            }
        }
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i8.ClassId) self).a;
                    i0 = ((api.i8.FqName) o0).d();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.i8.ClassId) self).b;
                    o0 = ((api.i8.FqName) o0).b();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i1 = 13;
                    api.i8.ClassId.a(i1);
                case 3:
                    return o0;
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.i8.ClassId) self).a;
                    o1 = ((api.i8.FqName) o1).b();
                    i2 = 46;
                    i3 = 47;
                    o1 = ((api.java.lang.String) o1).replace(i2, i3);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "/";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.i8.ClassId) self).b;
                    o1 = ((api.i8.FqName) o1).b();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    i1 = 14;
                    api.i8.ClassId.a(i1);
                case 6:
                    return o0;
            }
        }
    }

    /** d(Li8/f;)Li8/b; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 8;
                    api.i8.ClassId.a(i0);
                case 2:
                    o0 = api.i8.ClassId.$allocate();
                    o1 = ((api.i8.ClassId) self).h();
                    o2 = ((api.i8.ClassId) self).b;
                    arg1 = ((api.i8.FqName) o2).c(arg1);
                    i2 = ((api.i8.ClassId) self).c;
                    ((api.i8.ClassId) o0).$init(o1, arg1, i2);
                    return o0;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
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
                    i1 = 0;
                    o1 = null;
                    if (arg1 == null) { block = 11; continue; }
                case 3:
                    o2 = ((api.java.lang.Object) arg1).$getClass();
                    o3 = api.i8.ClassId.class;
                    if (o3 == o2) { block = 5; continue; }
                case 4:
                    block = 11; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.i8.ClassId.class);
                    o2 = ((api.i8.ClassId) self).a;
                    o3 = ((api.i8.ClassId) arg1).a;
                    i2 = ((api.i8.FqName) o2).$equals(o3);
                    if (i2 == 0) { block = 9; continue; }
                case 6:
                    o2 = ((api.i8.ClassId) self).b;
                    o3 = ((api.i8.ClassId) arg1).b;
                    i2 = ((api.i8.FqName) o2).$equals(o3);
                    if (i2 == 0) { block = 9; continue; }
                case 7:
                    i2 = ((api.i8.ClassId) self).c;
                    iA1 = ((api.i8.ClassId) arg1).c;
                    if (i2 != iA1) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i0 = i1;
                case 10:
                    return i0;
                case 11:
                    return i1;
            }
        }
    }

    /** g()Li8/b; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i8.ClassId) self).b;
                    o0 = ((api.i8.FqName) o0).e();
                    i1 = ((api.i8.FqName) o0).d();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o1 = api.i8.ClassId.$allocate();
                    o2 = ((api.i8.ClassId) self).h();
                    i3 = ((api.i8.ClassId) self).c;
                    ((api.i8.ClassId) o1).$init(o2, o0, i3);
                    o0 = o1;
                case 3:
                    return o0;
            }
        }
    }

    /** h()Li8/c; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i8.ClassId) self).a;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 5;
                    api.i8.ClassId.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.i8.ClassId) self).a;
        i0 = ((api.i8.FqName) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.i8.ClassId) self).b;
        i1 = ((api.i8.FqName) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.i8.ClassId) self).c;
        o1 = api.java.lang.Boolean.valueOf(i1);
        i1 = ((api.java.lang.Boolean) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** i()Li8/c; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i8.ClassId) self).b;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 6;
                    api.i8.ClassId.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** j()Li8/f; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i8.ClassId) self).b;
                    o0 = ((api.i8.FqName) o0).g();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 7;
                    api.i8.ClassId.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** k()Z */
    public static int k(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.i8.ClassId) self).c;
        return i0;
    }

    /** l()Z */
    public static int l(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.i8.ClassId) self).b;
        o0 = ((api.i8.FqName) o0).e();
        i0 = ((api.i8.FqName) o0).d();
        i0 = i0 ^ 1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i8.ClassId) self).a;
                    i0 = ((api.i8.FqName) o0).d();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "/";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.i8.ClassId) self).c();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 3; continue;
                case 2:
                    o0 = ((api.i8.ClassId) self).c();
                case 3:
                    return o0;
            }
        }
    }
}

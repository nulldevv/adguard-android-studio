package lowered.r8;

/** JvmClassName.java (r8.d) */
public final class JvmClassName {
    public String a;
    /** Li8/c; */
    public Object b;

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 5;
                    api.r8.JvmClassName.a(i0);
                case 2:
                    ((api.java.lang.Object) self).$init();
                    ((api.r8.JvmClassName) self).a = arg1;
                    return;
            }
        }
    }

    /** a(I)V */
    public static void a(int arg1) throws Throwable {
        Object o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 8;
                    i1 = 7;
                    i2 = 6;
                    i3 = 3;
                    if (arg1 == i3) { block = 5; continue; }
                case 1:
                    if (arg1 == i2) { block = 5; continue; }
                case 2:
                    if (arg1 == i1) { block = 5; continue; }
                case 3:
                    if (arg1 == i0) { block = 5; continue; }
                case 4:
                    o4 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 6; continue;
                case 5:
                    o4 = "@NotNull method %s.%s must not return null";
                case 6:
                    i5 = 2;
                    if (arg1 == i3) { block = 11; continue; }
                case 7:
                    if (arg1 == i2) { block = 11; continue; }
                case 8:
                    if (arg1 == i1) { block = 11; continue; }
                case 9:
                    if (arg1 == i0) { block = 11; continue; }
                case 10:
                    i6 = i3;
                    block = 12; continue;
                case 11:
                    i6 = i5;
                case 12:
                    o6 = new api.java.lang.Object[i6];
                    o7 = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
                    i8 = 0;
                    o8 = null;
                    switch (arg1) {
                        case 1: block = 16; continue;
                        case 2: block = 15; continue;
                        case 3: block = 14; continue;
                        case 4: block = 15; continue;
                        case 5: block = 13; continue;
                        case 6: block = 14; continue;
                        case 7: block = 14; continue;
                        case 8: block = 14; continue;
                    }
                case 13:
                    o9 = "internalName";
                    ((Object[]) o6)[i8] = o9;
                    block = 17; continue;
                case 14:
                    ((Object[]) o6)[i8] = o7;
                    block = 17; continue;
                case 15:
                    o9 = "fqName";
                    ((Object[]) o6)[i8] = o9;
                    block = 17; continue;
                case 16:
                    o9 = "classId";
                    ((Object[]) o6)[i8] = o9;
                case 17:
                    o8 = "byFqNameWithoutInnerClasses";
                    i9 = 1;
                    if (arg1 == i3) { block = 25; continue; }
                case 18:
                    if (arg1 == i2) { block = 24; continue; }
                case 19:
                    if (arg1 == i1) { block = 23; continue; }
                case 20:
                    if (arg1 == i0) { block = 22; continue; }
                case 21:
                    ((Object[]) o6)[i9] = o7;
                    block = 26; continue;
                case 22:
                    o7 = "getInternalName";
                    ((Object[]) o6)[i9] = o7;
                    block = 26; continue;
                case 23:
                    o7 = "getPackageFqName";
                    ((Object[]) o6)[i9] = o7;
                    block = 26; continue;
                case 24:
                    o7 = "getFqNameForClassNameWithoutDollars";
                    ((Object[]) o6)[i9] = o7;
                    block = 26; continue;
                case 25:
                    ((Object[]) o6)[i9] = o8;
                case 26:
                    switch (arg1) {
                        case 1: block = 30; continue;
                        case 2: block = 29; continue;
                        case 3: block = 31; continue;
                        case 4: block = 29; continue;
                        case 5: block = 28; continue;
                        case 6: block = 31; continue;
                        case 7: block = 31; continue;
                        case 8: block = 31; continue;
                    }
                case 27:
                    o7 = "byInternalName";
                    ((Object[]) o6)[i5] = o7;
                    block = 31; continue;
                case 28:
                    o7 = "<init>";
                    ((Object[]) o6)[i5] = o7;
                    block = 31; continue;
                case 29:
                    ((Object[]) o6)[i5] = o8;
                    block = 31; continue;
                case 30:
                    o7 = "byClassId";
                    ((Object[]) o6)[i5] = o7;
                case 31:
                    o4 = api.java.lang.String.format(o4, o6);
                    if (arg1 == i3) { block = 36; continue; }
                case 32:
                    if (arg1 == i2) { block = 36; continue; }
                case 33:
                    if (arg1 == i1) { block = 36; continue; }
                case 34:
                    if (arg1 == i0) { block = 36; continue; }
                case 35:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o4);
                    block = 37; continue;
                case 36:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o4);
                case 37:
                    throw (Throwable) oA0;
            }
        }
    }

    /** b(Li8/b;)Lr8/d; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    api.r8.JvmClassName.a(i0);
                case 2:
                    o0 = ((api.i8.ClassId) arg1).h();
                    arg1 = ((api.i8.ClassId) arg1).i();
                    arg1 = ((api.i8.FqName) arg1).b();
                    i1 = 36;
                    i2 = 46;
                    arg1 = ((api.java.lang.String) arg1).replace(i2, i1);
                    i1 = ((api.i8.FqName) o0).d();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.r8.JvmClassName.$allocate();
                    ((api.r8.JvmClassName) o0).$init(arg1);
                    block = 5; continue;
                case 4:
                    o1 = api.r8.JvmClassName.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o0 = ((api.i8.FqName) o0).b();
                    i4 = 47;
                    o0 = ((api.java.lang.String) o0).replace(i2, i4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = "/";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.r8.JvmClassName) o1).$init(arg1);
                    o0 = o1;
                case 5:
                    return o0;
            }
        }
    }

    /** c(Li8/c;)Lr8/d; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 2;
                    api.r8.JvmClassName.a(i0);
                case 2:
                    o0 = api.r8.JvmClassName.$allocate();
                    o1 = ((api.i8.FqName) arg1).b();
                    i2 = 46;
                    i3 = 47;
                    o1 = ((api.java.lang.String) o1).replace(i2, i3);
                    ((api.r8.JvmClassName) o0).$init(o1);
                    ((api.r8.JvmClassName) o0).b = arg1;
                    return o0;
            }
        }
    }

    /** d(Ljava/lang/String;)Lr8/d; */
    public static Object d(Object arg1) throws Throwable {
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
                    api.r8.JvmClassName.a(i0);
                case 2:
                    o0 = api.r8.JvmClassName.$allocate();
                    ((api.r8.JvmClassName) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** e()Li8/c; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, i3 = 0;
        o0 = api.i8.FqName.$allocate();
        o1 = ((api.r8.JvmClassName) self).a;
        i2 = 47;
        i3 = 46;
        o1 = ((api.java.lang.String) o1).replace(i2, i3);
        ((api.i8.FqName) o0).$init(o1);
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    if (arg1 == null) { block = 6; continue; }
                case 3:
                    o0 = ((api.java.lang.Object) self).$getClass();
                    o1 = ((api.java.lang.Object) arg1).$getClass();
                    if (o0 == o1) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = ((api.r8.JvmClassName) self).a;
                    arg1 = bridge.Runtime.cast(arg1, api.r8.JvmClassName.class);
                    arg1 = ((api.r8.JvmClassName) arg1).a;
                    iA1 = ((api.java.lang.String) o0).$equals(arg1);
                    return iA1;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** f()Ljava/lang/String; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.r8.JvmClassName) self).a;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 8;
                    api.r8.JvmClassName.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** g()Li8/c; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.r8.JvmClassName) self).a;
                    o1 = "/";
                    i0 = ((api.java.lang.String) o0).lastIndexOf(o1);
                    i1 = -1;
                    if (i0 != i1) { block = 4; continue; }
                case 1:
                    o0 = api.i8.FqName.c;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i1 = 7;
                    api.r8.JvmClassName.a(i1);
                case 3:
                    return o0;
                case 4:
                    o1 = api.i8.FqName.$allocate();
                    o2 = ((api.r8.JvmClassName) self).a;
                    i3 = 0;
                    o3 = null;
                    o0 = ((api.java.lang.String) o2).substring(i3, i0);
                    i2 = 47;
                    i3 = 46;
                    o0 = ((api.java.lang.String) o0).replace(i2, i3);
                    ((api.i8.FqName) o1).$init(o0);
                    return o1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.r8.JvmClassName) self).a;
        i0 = ((api.java.lang.String) o0).$hashCode();
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.r8.JvmClassName) self).a;
        return o0;
    }
}

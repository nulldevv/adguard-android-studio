package lowered.j7;

/** methodSignatureMapping.kt (j7.q) */
public final class q {
    /** Lj7/q; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.j7.q.$allocate();
        ((api.j7.q) o0).$init();
        api.j7.q.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.j7.o.class);
        arg1 = ((api.j7.q) self).l(arg1);
        return arg1;
    }

    /** b(LO6/i;)Ljava/lang/Object; */
    public static Object b(Object self, Object arg1) throws Throwable {
        arg1 = ((api.j7.q) self).j(arg1);
        return arg1;
    }

    /** c(Ljava/lang/String;)Ljava/lang/Object; */
    public static Object c(Object self, Object arg1) throws Throwable {
        arg1 = ((api.j7.q) self).h(arg1);
        return arg1;
    }

    /** d(Ljava/lang/String;)Ljava/lang/Object; */
    public static Object d(Object self, Object arg1) throws Throwable {
        arg1 = ((api.j7.q) self).i(arg1);
        return arg1;
    }

    /** e(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object e(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.j7.o.class);
        arg1 = ((api.j7.q) self).g(arg1);
        return arg1;
    }

    /** f()Ljava/lang/Object; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j7.q) self).k();
        return o0;
    }

    /** g(Lj7/o;)Lj7/o; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "possiblyPrimitiveType";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.j7.o$d ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.j7.o$d.class);
                    o1 = ((api.j7.o$d) o0).i();
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.j7.o$d) o0).i();
                    arg1 = ((api.z7.JvmPrimitiveType) arg1).getWrapperFqName();
                    arg1 = api.z7.JvmClassName.c(arg1);
                    arg1 = ((api.z7.JvmClassName) arg1).f();
                    o0 = "getInternalName(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    arg1 = ((api.j7.q) self).i(arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** h(Ljava/lang/String;)Lj7/o; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "representation";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    ((api.java.lang.CharSequence) arg1).length();
                    i0 = 0;
                    o0 = null;
                    i1 = ((api.java.lang.String) arg1).charAt(i0);
                    o2 = api.z7.JvmPrimitiveType.values();
                    i3 = java.lang.reflect.Array.getLength(o2);
                    i4 = i0;
                case 1:
                    i5 = 0;
                    o5 = null;
                    if (i4 >= i3) { block = 5; continue; }
                case 2:
                    o6 = ((Object[]) o2)[i4];
                    o7 = ((api.z7.JvmPrimitiveType) o6).getDesc();
                    i7 = ((api.java.lang.String) o7).charAt(i0);
                    if (i7 != i1) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    i4 = i4 + 1;
                    block = 1; continue;
                case 5:
                    o6 = o5;
                case 6:
                    if (o6 == null) { block = 8; continue; }
                case 7:
                    arg1 = api.j7.o$d.$allocate();
                    ((api.j7.o$d) arg1).$init(o6);
                    return arg1;
                case 8:
                    i2 = 86;
                    if (i1 != i2) { block = 10; continue; }
                case 9:
                    arg1 = api.j7.o$d.$allocate();
                    ((api.j7.o$d) arg1).$init(o5);
                    block = 16; continue;
                case 10:
                    i2 = 91;
                    o3 = "substring(...)";
                    i4 = 1;
                    if (i1 != i2) { block = 13; continue; }
                case 11:
                    o0 = api.j7.o$a.$allocate();
                    arg1 = ((api.java.lang.String) arg1).substring(i4);
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o3);
                    arg1 = ((api.j7.q) self).h(arg1);
                    ((api.j7.o$a) o0).$init(arg1);
                case 12:
                    arg1 = o0;
                    block = 16; continue;
                case 13:
                    i2 = 76;
                    if (i1 != i2) { block = 15; continue; }
                case 14:
                    i1 = 59;
                    i2 = 2;
                    i0 = api.V7.o.S(arg1, i1, i0, i2, o5);
                case 15:
                    o0 = api.j7.o$c.$allocate();
                    i1 = ((api.java.lang.String) arg1).length();
                    i1 = i1 - i4;
                    arg1 = ((api.java.lang.String) arg1).substring(i4, i1);
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o3);
                    ((api.j7.o$c) o0).$init(arg1);
                    block = 12; continue;
                case 16:
                    return arg1;
            }
        }
    }

    /** i(Ljava/lang/String;)Lj7/o$c; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "internalName";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.j7.o$c.$allocate();
        ((api.j7.o$c) o0).$init(arg1);
        return o0;
    }

    /** j(LO6/i;)Lj7/o; */
    public static Object j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "primitiveType";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.j7.q$a.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    switch (iA1) {
                        case 1: block = 9; continue;
                        case 2: block = 8; continue;
                        case 3: block = 7; continue;
                        case 4: block = 6; continue;
                        case 5: block = 5; continue;
                        case 6: block = 4; continue;
                        case 7: block = 3; continue;
                        case 8: block = 2; continue;
                    }
                case 1:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 2:
                    arg1 = api.j7.o.a;
                    arg1 = ((api.j7.o$b) arg1).d();
                    block = 10; continue;
                case 3:
                    arg1 = api.j7.o.a;
                    arg1 = ((api.j7.o$b) arg1).g();
                    block = 10; continue;
                case 4:
                    arg1 = api.j7.o.a;
                    arg1 = ((api.j7.o$b) arg1).e();
                    block = 10; continue;
                case 5:
                    arg1 = api.j7.o.a;
                    arg1 = ((api.j7.o$b) arg1).f();
                    block = 10; continue;
                case 6:
                    arg1 = api.j7.o.a;
                    arg1 = ((api.j7.o$b) arg1).h();
                    block = 10; continue;
                case 7:
                    arg1 = api.j7.o.a;
                    arg1 = ((api.j7.o$b) arg1).b();
                    block = 10; continue;
                case 8:
                    arg1 = api.j7.o.a;
                    arg1 = ((api.j7.o$b) arg1).c();
                    block = 10; continue;
                case 9:
                    arg1 = api.j7.o.a;
                    arg1 = ((api.j7.o$b) arg1).a();
                case 10:
                    return arg1;
            }
        }
    }

    /** k()Lj7/o; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = "java/lang/Class";
        o0 = ((api.j7.q) self).i(o0);
        return o0;
    }

    /** l(Lj7/o;)Ljava/lang/String; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.j7.o$a ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = 91;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    arg1 = bridge.Runtime.cast(arg1, api.j7.o$a.class);
                    arg1 = ((api.j7.o$a) arg1).i();
                    arg1 = ((api.j7.q) self).l(arg1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 8; continue;
                case 2:
                    i0 = (arg1 instanceof api.j7.o$d ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.j7.o$d.class);
                    arg1 = ((api.j7.o$d) arg1).i();
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.z7.JvmPrimitiveType) arg1).getDesc();
                    if (arg1 != null) { block = 8; continue; }
                case 5:
                    arg1 = "V";
                    block = 8; continue;
                case 6:
                    i0 = (arg1 instanceof api.j7.o$c ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = 76;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    arg1 = bridge.Runtime.cast(arg1, api.j7.o$c.class);
                    arg1 = ((api.j7.o$c) arg1).i();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    iA1 = 59;
                    ((api.java.lang.StringBuilder) o0).append$2(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                case 8:
                    return arg1;
                case 9:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }
}

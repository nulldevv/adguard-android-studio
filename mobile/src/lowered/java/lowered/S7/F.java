package lowered.S7;

/** propertiesConventionUtil.kt (S7.F) */
public final class F {

    /** a(Li8/f;)Ljava/util/List; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.i8.Name) arg1).d();
                    o1 = "asString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i1 = api.S7.JvmAbi.c(o0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.S7.F.b(arg1);
                    arg1 = api.f7.q.q(arg1);
                    return arg1;
                case 2:
                    i0 = api.S7.JvmAbi.d(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.S7.F.f(arg1);
                    return arg1;
                case 4:
                    o0 = api.S7.BuiltinSpecialProperties$g.a;
                    arg1 = ((api.S7.BuiltinSpecialProperties$g) o0).b(arg1);
                    return arg1;
            }
        }
    }

    /** b(Li8/f;)Li8/f; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "methodName";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i5 = 12;
                    i6 = 0;
                    o6 = null;
                    o2 = "get";
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = arg1;
                    o0 = api.S7.F.e(o1, o2, i3, o4, i5, o6);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i5 = 8;
                    i6 = 0;
                    o6 = null;
                    o2 = "is";
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = arg1;
                    o0 = api.S7.F.e(o1, o2, i3, o4, i5, o6);
                case 2:
                    return o0;
            }
        }
    }

    /** c(Li8/f;Z)Li8/f; */
    public static Object c(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, oA1 = null;
        int i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "methodName";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    if (arg2 == 0) { block = 3; continue; }
                case 1:
                    oA1 = "is";
                case 2:
                    o3 = oA1;
                    block = 4; continue;
                case 3:
                    arg2 = 0;
                    oA1 = null;
                    block = 2; continue;
                case 4:
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    o1 = "set";
                    i2 = 0;
                    o2 = null;
                    o0 = arg1;
                    arg1 = api.S7.F.e(o0, o1, i2, o3, i4, o5);
                    return arg1;
            }
        }
    }

    /** d(Li8/f;Ljava/lang/String;ZLjava/lang/String;)Li8/f; */
    public static Object d(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.i8.Name) arg1).k();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = ((api.i8.Name) arg1).f();
                    o2 = "getIdentifier(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    i2 = api.N8.o.K(o0, arg2, i2, i3, o1);
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    i2 = ((api.java.lang.String) o0).length();
                    i3 = ((api.java.lang.String) arg2).length();
                    if (i2 != i3) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    i2 = ((api.java.lang.String) arg2).length();
                    i2 = ((api.java.lang.String) o0).charAt(i2);
                    i3 = 97;
                    if (i3 > i2) { block = 9; continue; }
                case 7:
                    i3 = 123;
                    if (i2 >= i3) { block = 9; continue; }
                case 8:
                    return o1;
                case 9:
                    if (arg4 == null) { block = 11; continue; }
                case 10:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    ((api.java.lang.StringBuilder) arg1).append(arg4);
                    arg2 = api.N8.o.s0(o0, arg2);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg1 = api.i8.Name.j(arg1);
                    return arg1;
                case 11:
                    if (arg3 != 0) { block = 13; continue; }
                case 12:
                    return arg1;
                case 13:
                    arg1 = api.N8.o.s0(o0, arg2);
                    iA1 = 1;
                    arg1 = api.I8.a.c(arg1, iA1);
                    iA1 = api.i8.Name.l(arg1);
                    if (iA1 != 0) { block = 15; continue; }
                case 14:
                    return o1;
                case 15:
                    arg1 = api.i8.Name.j(arg1);
                    return arg1;
            }
        }
    }

    /** e(Li8/f;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)Li8/f; */
    public static Object e(Object arg1, Object arg2, int arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int iA3 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg5 & 4;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 1;
                case 2:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    iA3 = 0;
                    arg4 = null;
                case 4:
                    arg1 = api.S7.F.d(arg1, arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** f(Li8/f;)Ljava/util/List; */
    public static Object f(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "methodName";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = 0;
        o0 = null;
        o0 = api.S7.F.c(arg1, i0);
        i1 = 1;
        arg1 = api.S7.F.c(arg1, i1);
        arg1 = new api.i8.Name[] {(api.i8.Name) o0, (api.i8.Name) arg1};
        arg1 = api.f7.q.r(arg1);
        return arg1;
    }
}

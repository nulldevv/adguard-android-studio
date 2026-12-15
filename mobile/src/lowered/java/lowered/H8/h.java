package lowered.H8;

/** modifierChecks.kt (H8.h) */
public final class h {
    /** Li8/f; */
    public Object a;
    /** LN8/k; */
    public Object b;
    /** Ljava/util/Collection; */
    public Object c;
    /** Lkotlin/jvm/functions/Function1; */
    public Object d;
    /** [LH8/f; */
    public Object[] e;

    /** <init>(LN8/k;[LH8/f;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        o0 = "regex";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "checks";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "additionalChecks";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        i0 = java.lang.reflect.Array.getLength(arg2);
        arg2 = api.java.util.Arrays.copyOf(arg2, i0);
        o5 = arg2;
        o5 = bridge.Runtime.cast(o5, api.H8.f[].class);
        i1 = 0;
        o1 = null;
        i3 = 0;
        o3 = null;
        o0 = self;
        o2 = arg1;
        o4 = arg3;
        ((api.H8.h) o0).$init(o1, o2, o3, o4, o5);
        return;
    }

    /** <init>(LN8/k;[LH8/f;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.H8.h$b.e;
                case 2:
                    ((api.H8.h) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** <init>(Li8/f;LN8/k;Ljava/util/Collection;Lkotlin/jvm/functions/Function1;[LH8/f;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.H8.h) self).a = arg1;
        ((api.H8.h) self).b = arg2;
        ((api.H8.h) self).c = arg3;
        ((api.H8.h) self).d = arg4;
        ((api.H8.h) self).e = arg5;
        return;
    }

    /** <init>(Li8/f;[LH8/f;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "checks";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "additionalChecks";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        i0 = java.lang.reflect.Array.getLength(arg2);
        arg2 = api.java.util.Arrays.copyOf(arg2, i0);
        o5 = arg2;
        o5 = bridge.Runtime.cast(o5, api.H8.f[].class);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = self;
        o1 = arg1;
        o4 = arg3;
        ((api.H8.h) o0).$init(o1, o2, o3, o4, o5);
        return;
    }

    /** <init>(Li8/f;[LH8/f;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/h;)V */
    public static void initialize$5(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.H8.h$a.e;
                case 2:
                    ((api.H8.h) self).$init$2(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** <init>(Ljava/util/Collection;[LH8/f;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize$6(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = "nameList";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "checks";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "additionalChecks";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        i0 = java.lang.reflect.Array.getLength(arg2);
        arg2 = api.java.util.Arrays.copyOf(arg2, i0);
        o5 = arg2;
        o5 = bridge.Runtime.cast(o5, api.H8.f[].class);
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        o0 = self;
        o3 = arg1;
        o4 = arg3;
        ((api.H8.h) o0).$init(o1, o2, o3, o4, o5);
        return;
    }

    /** <init>(Ljava/util/Collection;[LH8/f;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/h;)V */
    public static void initialize$7(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.H8.h$c.e;
                case 2:
                    ((api.H8.h) self).$init$3(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** a(LJ7/y;)LH8/g; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "functionDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.H8.h) self).e;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) o0)[i2];
                    o3 = ((api.H8.f) o3).a(arg1);
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    arg1 = api.H8.g$b.$allocate();
                    ((api.H8.g$b) arg1).$init(o3);
                    return arg1;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    o0 = ((api.H8.h) self).d;
                    arg1 = ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    o0 = api.H8.g$b.$allocate();
                    ((api.H8.g$b) o0).$init(arg1);
                    return o0;
                case 7:
                    arg1 = api.H8.g$c.b;
                    return arg1;
            }
        }
    }

    /** b(LJ7/y;)Z */
    public static int b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "functionDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.H8.h) self).a;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.J7.Named) arg1).getName();
                    o2 = ((api.H8.h) self).a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o2);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    o0 = ((api.H8.h) self).b;
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    o0 = ((api.J7.Named) arg1).getName();
                    o0 = ((api.i8.Name) o0).d();
                    o2 = "asString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    o2 = ((api.H8.h) self).b;
                    i0 = ((api.N8.Regex$k) o2).e(o0);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    o0 = ((api.H8.h) self).c;
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    arg1 = ((api.J7.Named) arg1).getName();
                    iA1 = ((api.java.util.Collection) o0).contains(arg1);
                    if (iA1 != 0) { block = 9; continue; }
                case 8:
                    return i1;
                case 9:
                    iA1 = 1;
                    return iA1;
            }
        }
    }
}

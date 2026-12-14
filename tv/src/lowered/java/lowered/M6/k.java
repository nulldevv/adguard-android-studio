package lowered.M6;

/** M6.k */
public final class k {

    /** a(LM6/e;ILR6/b;Z)V */
    public static void a(Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        api.M6.k.f(arg1, arg2, arg3, arg4);
        return;
    }

    /** b(Ljava/lang/Class;LR6/b;)Ljava/lang/reflect/Method; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        arg1 = api.M6.k.j(arg1, arg2);
        return arg1;
    }

    /** c(LI7/O;LR6/b;)Ljava/util/List; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        arg1 = api.M6.k.o(arg1, arg2);
        return arg1;
    }

    /** d(LR6/b;Lkotlin/jvm/functions/Function1;)Ljava/util/List; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        arg1 = api.M6.k.q(arg1, arg2);
        return arg1;
    }

    /** e(LI7/G;)Ljava/lang/Class; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = api.M6.k.r(arg1);
        return arg1;
    }

    /** f(LM6/e;ILR6/b;Z)V */
    public static void f(Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.M6.g.a(arg1);
                    if (i0 != arg2) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.L6.F.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Inconsistent number of parameters in the descriptor and Java reflection object: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = api.M6.g.a(arg1);
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o2 = " != ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    oA1 = "\nCalling: ";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    ((api.java.lang.StringBuilder) o1).append$2(arg3);
                    oA1 = "\nParameter types: ";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    arg1 = ((api.M6.e) arg1).a();
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ")\nDefault: ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append$3(arg4);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.L6.F) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** g(Ljava/lang/Object;LR6/b;)Ljava/lang/Object; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "descriptor";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    i0 = (arg2 instanceof api.R6.V ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.R6.l0.class);
                    i0 = api.u7.h.e(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return arg1;
                case 3:
                    o0 = api.M6.k.k(arg2);
                    if (o0 == null) { block = 8; continue; }
                case 4:
                    o0 = api.M6.k.r(o0);
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    arg2 = api.M6.k.l(o0, arg2);
                    if (arg2 != null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.java.lang.reflect.Method) arg2).invoke(arg1, o0);
                case 8:
                    return arg1;
            }
        }
    }

    /** h(LM6/e;LR6/b;Z)LM6/e; */
    public static Object h(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "descriptor";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    i0 = api.u7.h.a(arg2);
                    if (i0 != 0) { block = 19; continue; }
                case 1:
                    o0 = ((api.R6.a) arg2).m0();
                    o1 = "getContextReceiverParameters(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    o2 = "getType(...)";
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.R6.Y.class);
                    o1 = ((api.R6.j0) o1).getType();
                    api.kotlin.jvm.internal.p.e(o1, o2);
                    i1 = api.u7.h.h(o1);
                    if (i1 == 0) { block = 5; continue; }
                case 7:
                    block = 19; continue;
                case 8:
                    o0 = ((api.R6.a) arg2).i();
                    o1 = "getValueParameters(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    if (i1 == 0) { block = 11; continue; }
                case 9:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    block = 15; continue;
                case 11:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 12:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 15; continue; }
                case 13:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.R6.k0.class);
                    o1 = ((api.R6.j0) o1).getType();
                    api.kotlin.jvm.internal.p.e(o1, o2);
                    i1 = api.u7.h.h(o1);
                    if (i1 == 0) { block = 12; continue; }
                case 14:
                    block = 19; continue;
                case 15:
                    o0 = ((api.R6.a) arg2).getReturnType();
                    if (o0 == null) { block = 18; continue; }
                case 16:
                    i0 = api.u7.h.c(o0);
                    i1 = 1;
                    if (i0 != i1) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    i0 = api.M6.k.p(arg2);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    o0 = api.M6.j.$allocate();
                    ((api.M6.j) o0).$init(arg2, arg1, arg3);
                    arg1 = o0;
                case 20:
                    return arg1;
            }
        }
    }

    /** i(LM6/e;LR6/b;ZILjava/lang/Object;)LM6/e; */
    public static Object i(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA2 = null;
                case 2:
                    arg1 = api.M6.k.h(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** j(Ljava/lang/Class;LR6/b;)Ljava/lang/reflect/Method; */
    public static Object j(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "box-impl";
                        o1 = api.M6.k.l(arg1, arg2);
                        o1 = ((api.java.lang.reflect.Method) o1).getReturnType();
                        o1 = new api.java.lang.Class[] {(api.java.lang.Class) o1};
                        o0 = ((api.java.lang.Class) arg1).getDeclaredMethod(o0, o1);
                        api.kotlin.jvm.internal.p.c(o0);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    o0 = api.L6.F.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "No box method found in inline class: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = " (calling ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append$2(arg2);
                    iA0 = 41;
                    ((api.java.lang.StringBuilder) o1).append$2(iA0);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.L6.F) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** k(LR6/b;)LI7/G; */
    public static Object k(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.R6.a) arg1).h0();
                    o1 = ((api.R6.a) arg1).b0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.R6.j0) o0).getType();
                    block = 11; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    arg1 = o0;
                    block = 11; continue;
                case 4:
                    i2 = (arg1 instanceof api.R6.l ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.R6.j0) o1).getType();
                    block = 11; continue;
                case 6:
                    arg1 = ((api.R6.n) arg1).b();
                    i1 = (arg1 instanceof api.R6.e ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.e.class);
                    block = 9; continue;
                case 8:
                    arg1 = o0;
                case 9:
                    if (arg1 == null) { block = 3; continue; }
                case 10:
                    arg1 = ((api.R6.e) arg1).r();
                case 11:
                    return arg1;
            }
        }
    }

    /** l(Ljava/lang/Class;LR6/b;)Ljava/lang/reflect/Method; */
    public static Object l(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "descriptor";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                case 1:
                    try {
                        o0 = "unbox-impl";
                        i1 = 0;
                        o1 = null;
                        o0 = ((api.java.lang.Class) arg1).getDeclaredMethod(o0, o1);
                        api.kotlin.jvm.internal.p.c(o0);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o0;
                case 3:
                    o0 = api.L6.F.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "No unbox method found in inline class: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = " (calling ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append$2(arg2);
                    iA0 = 41;
                    ((api.java.lang.StringBuilder) o1).append$2(iA0);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.L6.F) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** m(LI7/O;)Ljava/util/List; */
    public static Object m(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.I7.p0.a(arg1);
                    o0 = api.M6.k.n(o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 8; continue; }
                case 1:
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i4 = api.n6.q.x(o0, i3);
                    ((api.java.util.ArrayList) o2).$init(i4);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "unbox-impl-";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.java.util.Collection) o2).add(o4);
                    block = 2; continue;
                case 4:
                    arg1 = ((api.I7.G) arg1).J0();
                    arg1 = ((api.I7.h0) arg1).q();
                    o0 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor";
                    api.kotlin.jvm.internal.p.d(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.R6.e.class);
                    arg1 = api.L6.N.s(arg1);
                    api.kotlin.jvm.internal.p.c(arg1);
                    o0 = api.java.util.ArrayList.$allocate();
                    i3 = api.n6.q.x(o2, i3);
                    ((api.java.util.ArrayList) o0).$init(i3);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o3 = ((api.java.lang.Class) arg1).getDeclaredMethod(o3, o1);
                    ((api.java.util.Collection) o0).add(o3);
                    block = 5; continue;
                case 7:
                    return o0;
                case 8:
                    return o1;
            }
        }
    }

    /** n(LI7/O;)Ljava/util/List; */
    public static Object n(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.u7.h.i(arg1);
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    arg1 = ((api.I7.G) arg1).J0();
                    arg1 = ((api.I7.h0) arg1).q();
                    o0 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor";
                    api.kotlin.jvm.internal.p.d(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.R6.e.class);
                    arg1 = api.y7.c.q(arg1);
                    api.kotlin.jvm.internal.p.c(arg1);
                    arg1 = ((api.R6.I) arg1).b();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.m6.n.class);
                    o2 = ((api.m6.n) o1).a();
                    o2 = bridge.Runtime.cast(o2, api.q7.f.class);
                    o1 = ((api.m6.n) o1).b();
                    o1 = bridge.Runtime.cast(o1, api.I7.O.class);
                    o1 = api.M6.k.n(o1);
                    if (o1 == null) { block = 7; continue; }
                case 4:
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.n6.q.x(o1, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 8; continue; }
                case 6:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = ((api.q7.f) o2).g();
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    i6 = 45;
                    ((api.java.lang.StringBuilder) o5).append$2(i6);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.java.util.Collection) o3).add(o4);
                    block = 5; continue;
                case 7:
                    o1 = ((api.q7.f) o2).g();
                    o3 = api.n6.q.e(o1);
                case 8:
                    api.n6.q.C(o0, o3);
                    block = 2; continue;
                case 9:
                    i0 = 0;
                    o0 = null;
                case 10:
                    return o0;
            }
        }
    }

    /** o(LI7/O;LR6/b;)Ljava/util/List; */
    public static Object o(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.M6.k.m(arg1);
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    arg1 = api.M6.k.r(arg1);
                    if (arg1 == null) { block = 4; continue; }
                case 2:
                    arg1 = api.M6.k.l(arg1, arg2);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    o0 = api.n6.q.e(arg1);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return o0;
            }
        }
    }

    /** p(LR6/b;)Z */
    public static int p(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.M6.k.k(arg1);
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    iA0 = api.u7.h.h(arg1);
                    i1 = 1;
                    if (iA0 != i1) { block = 3; continue; }
                case 2:
                    i0 = i1;
                case 3:
                    return i0;
            }
        }
    }

    /** q(LR6/b;Lkotlin/jvm/functions/Function1;)Ljava/util/List; */
    public static Object q(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.R6.a) arg1).h0();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.R6.j0) o1).getType();
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    ((api.java.util.ArrayList) o0).add(o1);
                    block = 11; continue;
                case 5:
                    i1 = (arg1 instanceof api.R6.l ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    arg2 = arg1;
                    arg2 = bridge.Runtime.cast(arg2, api.R6.l.class);
                    arg2 = ((api.R6.l) arg2).y();
                    o1 = "getConstructedClass(...)";
                    api.kotlin.jvm.internal.p.e(arg2, o1);
                    i1 = ((api.R6.i) arg2).J();
                    if (i1 == 0) { block = 11; continue; }
                case 7:
                    arg2 = ((api.R6.e) arg2).b();
                    o1 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor";
                    api.kotlin.jvm.internal.p.d(arg2, o1);
                    arg2 = bridge.Runtime.cast(arg2, api.R6.e.class);
                    arg2 = ((api.R6.e) arg2).r();
                    ((api.java.util.ArrayList) o0).add(arg2);
                    block = 11; continue;
                case 8:
                    o1 = ((api.R6.n) arg1).b();
                    o2 = "getContainingDeclaration(...)";
                    api.kotlin.jvm.internal.p.e(o1, o2);
                    i2 = (o1 instanceof api.R6.e ? 1 : 0);
                    if (i2 == 0) { block = 11; continue; }
                case 9:
                    arg2 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o1);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) arg2).booleanValue();
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    o1 = bridge.Runtime.cast(o1, api.R6.e.class);
                    arg2 = ((api.R6.e) o1).r();
                    ((api.java.util.ArrayList) o0).add(arg2);
                case 11:
                    arg1 = ((api.R6.a) arg1).i();
                    arg2 = "getValueParameters(...)";
                    api.kotlin.jvm.internal.p.e(arg1, arg2);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 12:
                    iA1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.R6.k0.class);
                    arg2 = ((api.R6.j0) arg2).getType();
                    ((api.java.util.Collection) o0).add(arg2);
                    block = 12; continue;
                case 14:
                    return o0;
            }
        }
    }

    /** r(LI7/G;)Ljava/lang/Class; */
    public static Object r(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I7.G) arg1).J0();
                    o0 = ((api.I7.h0) o0).q();
                    o0 = api.M6.k.s(o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i2 = api.I7.t0.l(arg1);
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    arg1 = api.u7.h.k(arg1);
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    i2 = api.I7.t0.l(arg1);
                    if (i2 != 0) { block = 9; continue; }
                case 7:
                    iA0 = api.O6.h.s0(arg1);
                    if (iA0 != 0) { block = 9; continue; }
                case 8:
                    return o0;
                case 9:
                    return o1;
            }
        }
    }

    /** s(LR6/m;)Ljava/lang/Class; */
    public static Object s(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.R6.e ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    i0 = api.u7.h.b(arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.R6.e.class);
                    o1 = api.L6.N.s(o0);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    o1 = api.L6.F.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Class object for the class ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o0 = ((api.R6.J) o0).getName();
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = " cannot be found (classId=";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.R6.h.class);
                    arg1 = api.y7.c.k(arg1);
                    ((api.java.lang.StringBuilder) o2).append$2(arg1);
                    iA0 = 41;
                    ((api.java.lang.StringBuilder) o2).append$2(iA0);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.L6.F) o1).$init(arg1);
                    throw (Throwable) o1;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    return o1;
            }
        }
    }

    /** t(LR6/h;)Ljava/lang/String; */
    public static Object t(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = api.y7.c.k(arg1);
        api.kotlin.jvm.internal.p.c(arg1);
        arg1 = ((api.q7.b) arg1).c();
        o0 = "asString(...)";
        api.kotlin.jvm.internal.p.e(arg1, o0);
        arg1 = api.p7.b.b(arg1);
        return arg1;
    }
}

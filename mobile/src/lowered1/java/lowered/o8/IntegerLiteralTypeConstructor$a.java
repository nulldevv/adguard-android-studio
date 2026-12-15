package lowered.o8;

/** IntegerLiteralTypeConstructor.kt (o8.n$a) */
public final class IntegerLiteralTypeConstructor$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.o8.IntegerLiteralTypeConstructor$a) self).$init();
        return;
    }

    /** a(Ljava/util/Collection;Lo8/n$a$a;)LA8/O; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 7; continue; }
                case 3:
                    o0 = ((api.java.util.Iterator) arg1).next();
                case 4:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.A8.KotlinType$O.class);
                    o0 = bridge.Runtime.cast(o0, api.A8.KotlinType$O.class);
                    o2 = api.o8.IntegerLiteralTypeConstructor.f;
                    o0 = ((api.o8.IntegerLiteralTypeConstructor$a) o2).c(o0, o1, arg2);
                    block = 4; continue;
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.A8.KotlinType$O.class);
                    return o0;
                case 7:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Empty collection can\'t be reduced.";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(Ljava/util/Collection;)LA8/O; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "types";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.o8.IntegerLiteralTypeConstructor$a$a.INTERSECTION_TYPE;
        arg1 = ((api.o8.IntegerLiteralTypeConstructor$a) self).a(arg1, o0);
        return arg1;
    }

    /** c(LA8/O;LA8/O;Lo8/n$a$a;)LA8/O; */
    public static Object c(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 10; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    o1 = ((api.A8.KotlinType$G) arg1).J0();
                    o2 = ((api.A8.KotlinType$G) arg2).J0();
                    i3 = (o1 instanceof api.o8.IntegerLiteralTypeConstructor ? 1 : 0);
                    if (i3 == 0) { block = 6; continue; }
                case 4:
                    i4 = (o2 instanceof api.o8.IntegerLiteralTypeConstructor ? 1 : 0);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.o8.IntegerLiteralTypeConstructor.class);
                    o2 = bridge.Runtime.cast(o2, api.o8.IntegerLiteralTypeConstructor.class);
                    o0 = ((api.o8.IntegerLiteralTypeConstructor$a) self).e(o1, o2, arg3);
                    block = 10; continue;
                case 6:
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    o1 = bridge.Runtime.cast(o1, api.o8.IntegerLiteralTypeConstructor.class);
                    o0 = ((api.o8.IntegerLiteralTypeConstructor$a) self).d(o1, arg2);
                    block = 10; continue;
                case 8:
                    iA2 = (o2 instanceof api.o8.IntegerLiteralTypeConstructor ? 1 : 0);
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    o2 = bridge.Runtime.cast(o2, api.o8.IntegerLiteralTypeConstructor.class);
                    o0 = ((api.o8.IntegerLiteralTypeConstructor$a) self).d(o2, arg1);
                case 10:
                    return o0;
            }
        }
    }

    /** d(Lo8/n;LA8/O;)LA8/O; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.o8.IntegerLiteralTypeConstructor) arg1).g();
                    iA1 = ((api.java.util.Set) arg1).contains(arg2);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg2 = null;
                case 3:
                    return arg2;
            }
        }
    }

    /** e(Lo8/n;Lo8/n;Lo8/n$a$a;)LA8/O; */
    public static Object e(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i5 = 0, iA3 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o8.IntegerLiteralTypeConstructor$a$b.a;
                    iA3 = ((api.java.lang.Enum) arg3).ordinal();
                    iA3 = ((int[]) o0)[iA3];
                    i0 = 1;
                    if (iA3 == i0) { block = 5; continue; }
                case 1:
                    i0 = 2;
                    if (iA3 != i0) { block = 4; continue; }
                case 2:
                    arg3 = ((api.o8.IntegerLiteralTypeConstructor) arg1).g();
                    arg2 = ((api.o8.IntegerLiteralTypeConstructor) arg2).g();
                    arg2 = api.f7.q.e1(arg3, arg2);
                case 3:
                    o4 = arg2;
                    block = 6; continue;
                case 4:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    arg3 = ((api.o8.IntegerLiteralTypeConstructor) arg1).g();
                    arg2 = ((api.o8.IntegerLiteralTypeConstructor) arg2).g();
                    arg2 = api.f7.q.q0(arg3, arg2);
                    block = 3; continue;
                case 6:
                    arg2 = api.o8.IntegerLiteralTypeConstructor.$allocate();
                    l1 = api.o8.IntegerLiteralTypeConstructor.e(arg1);
                    o3 = api.o8.IntegerLiteralTypeConstructor.c(arg1);
                    i5 = 0;
                    o5 = null;
                    o0 = arg2;
                    ((api.o8.IntegerLiteralTypeConstructor) o0).$init(l1, o3, o4, o5);
                    arg1 = api.A8.TypeAttributes$d0.i;
                    arg1 = ((api.A8.TypeAttributes$a) arg1).i();
                    iA3 = 0;
                    arg3 = null;
                    arg1 = api.A8.KotlinTypeFactory$H.e(arg1, arg2, iA3);
                    return arg1;
            }
        }
    }
}

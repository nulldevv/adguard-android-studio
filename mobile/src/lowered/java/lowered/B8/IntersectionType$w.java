package lowered.B8;

/** IntersectionType.kt (B8.w) */
public final class IntersectionType$w {
    /** LB8/w; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.B8.IntersectionType$w.$allocate();
        ((api.B8.IntersectionType$w) o0).$init();
        api.B8.IntersectionType$w.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LB8/w;LA8/G;LA8/G;)Z */
    public static int a(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.B8.IntersectionType$w) arg1).e(arg2, arg3);
        return iA0;
    }

    /** b(Ljava/util/Collection;Lkotlin/jvm/functions/Function2;)Ljava/util/Collection; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init(arg1);
                    arg1 = ((api.java.util.ArrayList) o0).iterator();
                    o1 = "iterator(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.A8.KotlinType$O.class);
                    i2 = ((api.java.util.Collection) o0).isEmpty();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    o2 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 1; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.A8.KotlinType$O.class);
                    if (o3 == o1) { block = 5; continue; }
                case 7:
                    api.kotlin.jvm.internal.Intrinsics.d(o3);
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    o3 = ((api.kotlin.jvm.functions.Function2) arg2).invoke(o3, o1);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Boolean.class);
                    i3 = ((api.java.lang.Boolean) o3).booleanValue();
                    if (i3 == 0) { block = 5; continue; }
                case 8:
                    ((api.java.util.Iterator) arg1).remove();
                    block = 1; continue;
                case 9:
                    return o0;
            }
        }
    }

    /** c(Ljava/util/List;)LA8/O; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "types";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    ((api.java.util.List) arg1).size();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    i3 = 1;
                    i4 = 10;
                    if (i2 == 0) { block = 10; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.A8.KotlinType$O.class);
                    o5 = ((api.A8.KotlinType$G) o2).J0();
                    i5 = (o5 instanceof api.A8.IntersectionTypeConstructor ? 1 : 0);
                    if (i5 == 0) { block = 9; continue; }
                case 3:
                    o5 = ((api.A8.KotlinType$G) o2).J0();
                    o5 = ((api.A8.TypeConstructor) o5).p();
                    o6 = "getSupertypes(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o6);
                    o6 = api.java.util.ArrayList.$allocate();
                    i4 = api.f7.q.x(o5, i4);
                    ((api.java.util.ArrayList) o6).$init(i4);
                    o4 = ((api.java.lang.Iterable) o5).iterator();
                case 4:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 8; continue; }
                case 5:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.A8.KotlinType$G.class);
                    api.kotlin.jvm.internal.Intrinsics.d(o5);
                    o5 = api.A8.D.d(o5);
                    i7 = ((api.A8.KotlinType$G) o2).K0();
                    if (i7 == 0) { block = 7; continue; }
                case 6:
                    o5 = ((api.A8.KotlinType$O) o5).Q0(i3);
                case 7:
                    ((api.java.util.Collection) o6).add(o5);
                    block = 4; continue;
                case 8:
                    ((api.java.util.ArrayList) o0).addAll(o6);
                    block = 1; continue;
                case 9:
                    ((api.java.util.ArrayList) o0).add(o2);
                    block = 1; continue;
                case 10:
                    o1 = api.B8.IntersectionType$a.START;
                    o2 = ((api.java.lang.Iterable) o0).iterator();
                case 11:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 13; continue; }
                case 12:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o5 = bridge.Runtime.cast(o5, api.A8.KotlinType$w0.class);
                    o1 = ((api.B8.IntersectionType$a) o1).combine(o5);
                    block = 11; continue;
                case 13:
                    o2 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o2).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 14:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 20; continue; }
                case 15:
                    o5 = ((api.java.util.Iterator) o0).next();
                    o5 = bridge.Runtime.cast(o5, api.A8.KotlinType$O.class);
                    o6 = api.B8.IntersectionType$a.NOT_NULL;
                    if (o1 != o6) { block = 19; continue; }
                case 16:
                    i6 = (o5 instanceof api.B8.NewCapturedType$i ? 1 : 0);
                    if (i6 == 0) { block = 18; continue; }
                case 17:
                    o5 = bridge.Runtime.cast(o5, api.B8.NewCapturedType$i.class);
                    o5 = api.A8.SpecialTypes$T.k(o5);
                case 18:
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o5 = api.A8.SpecialTypes$T.i(o5, i6, i3, o7);
                case 19:
                    ((api.java.util.Collection) o2).add(o5);
                    block = 14; continue;
                case 20:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = api.f7.q.x(arg1, i4);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 21:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 23; continue; }
                case 22:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.A8.KotlinType$O.class);
                    o1 = ((api.A8.KotlinType$G) o1).I0();
                    ((api.java.util.Collection) o0).add(o1);
                    block = 21; continue;
                case 23:
                    arg1 = ((api.java.lang.Iterable) o0).iterator();
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 28; continue; }
                case 24:
                    o0 = ((api.java.util.Iterator) arg1).next();
                case 25:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 27; continue; }
                case 26:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.A8.TypeAttributes$d0.class);
                    o0 = bridge.Runtime.cast(o0, api.A8.TypeAttributes$d0.class);
                    o0 = ((api.A8.TypeAttributes$d0) o0).j(o1);
                    block = 25; continue;
                case 27:
                    o0 = bridge.Runtime.cast(o0, api.A8.TypeAttributes$d0.class);
                    arg1 = ((api.B8.IntersectionType$w) self).d(o2);
                    arg1 = ((api.A8.KotlinType$O) arg1).R0(o0);
                    return arg1;
                case 28:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    o0 = "Empty collection can\'t be reduced.";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** d(Ljava/util/Set;)LA8/O; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.Set) arg1).size();
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.L0(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.A8.KotlinType$O.class);
                    return arg1;
                case 2:
                    o0 = api.B8.IntersectionType$b.$allocate();
                    ((api.B8.IntersectionType$b) o0).$init(arg1);
                    o0 = api.B8.IntersectionType$c.$allocate();
                    ((api.B8.IntersectionType$c) o0).$init(self);
                    o0 = ((api.B8.IntersectionType$w) self).b(arg1, o0);
                    ((api.java.util.Collection) o0).isEmpty();
                    o1 = api.o8.IntegerLiteralTypeConstructor.f;
                    o1 = ((api.o8.IntegerLiteralTypeConstructor$a) o1).b(o0);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    o1 = api.B8.IntersectionType$d.$allocate();
                    o2 = api.B8.NewKotlinTypeChecker$l.b;
                    o2 = ((api.B8.NewKotlinTypeChecker$a) o2).a();
                    ((api.B8.IntersectionType$d) o1).$init(o2);
                    o0 = ((api.B8.IntersectionType$w) self).b(o0, o1);
                    ((api.java.util.Collection) o0).isEmpty();
                    i1 = ((api.java.util.Collection) o0).size();
                    i2 = 2;
                    if (i1 >= i2) { block = 6; continue; }
                case 5:
                    arg1 = api.f7.q.L0(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.A8.KotlinType$O.class);
                    return arg1;
                case 6:
                    o0 = api.A8.IntersectionTypeConstructor.$allocate();
                    ((api.A8.IntersectionTypeConstructor) o0).$init(arg1);
                    arg1 = ((api.A8.IntersectionTypeConstructor) o0).d();
                    return arg1;
            }
        }
    }

    /** e(LA8/G;LA8/G;)Z */
    public static int e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.B8.NewKotlinTypeChecker$l.b;
                    o0 = ((api.B8.NewKotlinTypeChecker$a) o0).a();
                    i1 = ((api.B8.NewKotlinTypeChecker$m) o0).b(arg1, arg2);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.B8.NewKotlinTypeChecker$m) o0).b(arg2, arg1);
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }
}

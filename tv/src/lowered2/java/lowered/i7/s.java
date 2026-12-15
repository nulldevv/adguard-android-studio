package lowered.i7;

/** typeEnhancementUtils.kt (i7.s) */
public final class s {

    /** a(Li7/e;Ljava/util/Collection;ZZZ)Li7/e; */
    public static Object a(Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA2 = null, oA3 = null, oA4 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "superQualifiers";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.i7.e.class);
                    o2 = api.i7.s.b(o2);
                    if (o2 == null) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 1; continue;
                case 4:
                    o0 = api.n6.q.d1(o0);
                    o1 = api.i7.s.b(arg1);
                    o0 = api.i7.s.d(o0, o1, arg3);
                    if (o0 != null) { block = 10; continue; }
                case 5:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = ((api.java.lang.Iterable) arg2).iterator();
                case 6:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 9; continue; }
                case 7:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.i7.e.class);
                    o3 = ((api.i7.e) o3).d();
                    if (o3 == null) { block = 6; continue; }
                case 8:
                    ((api.java.util.Collection) o1).add(o3);
                    block = 6; continue;
                case 9:
                    o1 = api.n6.q.d1(o1);
                    o2 = ((api.i7.e) arg1).d();
                    o1 = api.i7.s.d(o1, o2, arg3);
                    block = 11; continue;
                case 10:
                    o1 = o0;
                case 11:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o3 = ((api.java.lang.Iterable) arg2).iterator();
                case 12:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 15; continue; }
                case 13:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.i7.e.class);
                    o4 = ((api.i7.e) o4).c();
                    if (o4 == null) { block = 12; continue; }
                case 14:
                    ((api.java.util.Collection) o2).add(o4);
                    block = 12; continue;
                case 15:
                    o2 = api.n6.q.d1(o2);
                    o3 = api.i7.f.MUTABLE;
                    o4 = api.i7.f.READ_ONLY;
                    o5 = ((api.i7.e) arg1).c();
                    oA2 = api.i7.s.e(o2, o3, o4, o5, arg3);
                    oA2 = bridge.Runtime.cast(oA2, api.i7.f.class);
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 21; continue; }
                case 16:
                    if (arg5 != 0) { block = 21; continue; }
                case 17:
                    if (arg4 == 0) { block = 20; continue; }
                case 18:
                    oA3 = api.i7.h.NULLABLE;
                    if (o1 != oA3) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    o2 = o1;
                case 21:
                    oA3 = api.i7.h.NOT_NULL;
                    arg5 = 0;
                    oA4 = null;
                    i3 = 1;
                    if (o2 != oA3) { block = 29; continue; }
                case 22:
                    iA0 = ((api.i7.e) arg1).b();
                    if (iA0 != 0) { block = 28; continue; }
                case 23:
                    iA0 = ((api.java.util.Collection) arg2).isEmpty();
                    if (iA0 == 0) { block = 25; continue; }
                case 24:
                    block = 29; continue;
                case 25:
                    arg1 = ((api.java.lang.Iterable) arg2).iterator();
                case 26:
                    iA1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA1 == 0) { block = 29; continue; }
                case 27:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.i7.e.class);
                    iA1 = ((api.i7.e) arg2).b();
                    if (iA1 == 0) { block = 26; continue; }
                case 28:
                    iA0 = i3;
                    block = 30; continue;
                case 29:
                    iA0 = arg5;
                case 30:
                    if (o2 == null) { block = 33; continue; }
                case 31:
                    if (o0 == o1) { block = 33; continue; }
                case 32:
                    arg5 = i3;
                case 33:
                    arg2 = api.i7.e.$allocate();
                    ((api.i7.e) arg2).$init(o2, oA2, iA0, arg5);
                    return arg2;
            }
        }
    }

    /** b(Li7/e;)Li7/h; */
    public static Object b(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.i7.e) arg1).e();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.i7.e) arg1).d();
                case 3:
                    return arg1;
            }
        }
    }

    /** c(LI7/r0;LM7/i;)Z */
    public static int c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = api.a7.JvmAnnotationNames$B.v;
        o1 = "ENHANCED_NULLABILITY_ANNOTATION";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        iA0 = ((api.I7.TypeSystemCommonBackendContext) arg1).S(arg2, o0);
        return iA0;
    }

    /** d(Ljava/util/Set;Li7/h;Z)Li7/h; */
    public static Object d(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.i7.h.FORCE_FLEXIBILITY;
                    if (arg2 != o0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.i7.h.NOT_NULL;
                    o1 = api.i7.h.NULLABLE;
                    arg1 = api.i7.s.e(arg1, o0, o1, arg2, arg3);
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.i7.h.class);
                case 3:
                    return o0;
            }
        }
    }

    /** e(Ljava/util/Set;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Z)Ljava/lang/Object; */
    public static Object e(Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg5 == 0) { block = 12; continue; }
                case 1:
                    arg5 = ((api.java.util.Set) arg1).contains(arg2);
                    i0 = 0;
                    o0 = null;
                    if (arg5 == 0) { block = 3; continue; }
                case 2:
                    arg1 = arg2;
                    block = 6; continue;
                case 3:
                    iA0 = ((api.java.util.Set) arg1).contains(arg3);
                    if (iA0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = arg3;
                    block = 6; continue;
                case 5:
                    arg1 = o0;
                case 6:
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(arg1, arg2);
                    if (iA1 == 0) { block = 9; continue; }
                case 7:
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(arg4, arg3);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    arg4 = o0;
                    block = 11; continue;
                case 9:
                    if (arg4 != null) { block = 11; continue; }
                case 10:
                    arg4 = arg1;
                case 11:
                    return arg4;
                case 12:
                    if (arg4 == null) { block = 16; continue; }
                case 13:
                    arg2 = api.n6.V.m(arg1, arg4);
                    arg2 = api.n6.q.d1(arg2);
                    if (arg2 != null) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    arg1 = arg2;
                case 16:
                    arg1 = api.n6.q.N0(arg1);
                    return arg1;
            }
        }
    }
}

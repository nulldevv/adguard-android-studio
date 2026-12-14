package lowered.J6;

/** J6.e */
public final class e {

    /** a(LI7/d0;LI7/h0;Ljava/util/List;Z)LI7/O; */
    public static Object a(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I7.h0) arg2).getParameters();
                    o1 = "getParameters(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    o4 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(arg3, i1);
                    ((api.java.util.ArrayList) o4).$init(i1);
                    arg3 = ((api.java.lang.Iterable) arg3).iterator();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i2 == 0) { block = 20; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) arg3).next();
                    i3 = i1 + 1;
                    if (i1 >= 0) { block = 4; continue; }
                case 3:
                    api.n6.q.w();
                case 4:
                    o2 = bridge.Runtime.cast(o2, api.I6.p.class);
                    o5 = ((api.I6.p) o2).c();
                    o5 = bridge.Runtime.cast(o5, api.L6.C.class);
                    if (o5 == null) { block = 6; continue; }
                case 5:
                    o5 = ((api.L6.C) o5).n();
                    block = 7; continue;
                case 6:
                    i5 = 0;
                    o5 = null;
                case 7:
                    o2 = ((api.I6.p) o2).d();
                    i6 = -1;
                    if (o2 != null) { block = 9; continue; }
                case 8:
                    i2 = i6;
                    block = 10; continue;
                case 9:
                    o7 = api.J6.e$a.a;
                    i2 = ((api.java.lang.Enum) o2).ordinal();
                    i2 = ((int[]) o7)[i2];
                case 10:
                    if (i2 == i6) { block = 18; continue; }
                case 11:
                    i1 = 1;
                    if (i2 == i1) { block = 17; continue; }
                case 12:
                    i1 = 2;
                    if (i2 == i1) { block = 16; continue; }
                case 13:
                    i1 = 3;
                    if (i2 != i1) { block = 15; continue; }
                case 14:
                    o1 = api.I7.n0.$allocate();
                    o2 = api.I7.x0.OUT_VARIANCE;
                    api.kotlin.jvm.internal.p.c(o5);
                    ((api.I7.n0) o1).$init(o2, o5);
                    block = 19; continue;
                case 15:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
                case 16:
                    o1 = api.I7.n0.$allocate();
                    o2 = api.I7.x0.IN_VARIANCE;
                    api.kotlin.jvm.internal.p.c(o5);
                    ((api.I7.n0) o1).$init(o2, o5);
                    block = 19; continue;
                case 17:
                    o1 = api.I7.n0.$allocate();
                    o2 = api.I7.x0.INVARIANT;
                    api.kotlin.jvm.internal.p.c(o5);
                    ((api.I7.n0) o1).$init(o2, o5);
                    block = 19; continue;
                case 18:
                    o2 = api.I7.V.$allocate();
                    o1 = ((api.java.util.List) o0).get(i1);
                    o5 = "get(...)";
                    api.kotlin.jvm.internal.p.e(o1, o5);
                    o1 = bridge.Runtime.cast(o1, api.R6.g0.class);
                    ((api.I7.V) o2).$init(o1);
                    o1 = o2;
                case 19:
                    ((api.java.util.Collection) o4).add(o1);
                    i1 = i3;
                    block = 1; continue;
                case 20:
                    i7 = 16;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    o2 = arg1;
                    o3 = arg2;
                    i5 = arg4;
                    arg1 = api.I7.H.j(o2, o3, o4, i5, o6, i7, o8);
                    return arg1;
            }
        }
    }

    /** b(LI6/d;Ljava/util/List;ZLjava/util/List;)LI6/n; */
    public static Object b(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "arguments";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "annotations";
                    api.kotlin.jvm.internal.p.f(arg4, o0);
                    i0 = (arg1 instanceof api.L6.l ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.L6.l.class);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    if (o0 == null) { block = 11; continue; }
                case 4:
                    o0 = ((api.L6.l) o0).n();
                    if (o0 == null) { block = 11; continue; }
                case 5:
                    arg1 = ((api.R6.h) o0).h();
                    o0 = "getTypeConstructor(...)";
                    api.kotlin.jvm.internal.p.e(arg1, o0);
                    o0 = ((api.I7.h0) arg1).getParameters();
                    o2 = "getParameters(...)";
                    api.kotlin.jvm.internal.p.e(o0, o2);
                    i2 = ((api.java.util.List) o0).size();
                    i3 = ((api.java.util.List) arg2).size();
                    if (i2 != i3) { block = 10; continue; }
                case 6:
                    iA3 = ((api.java.util.List) arg4).isEmpty();
                    if (iA3 == 0) { block = 8; continue; }
                case 7:
                    arg4 = api.I7.d0.i;
                    arg4 = ((api.I7.d0$a) arg4).i();
                    block = 9; continue;
                case 8:
                    arg4 = api.I7.d0.i;
                    arg4 = ((api.I7.d0$a) arg4).i();
                case 9:
                    o0 = api.L6.C.$allocate();
                    arg1 = api.J6.e.a(arg4, arg1, arg2, arg3);
                    iA1 = 2;
                    ((api.L6.C) o0).$init(arg1, o1, iA1, o1);
                    return o0;
                case 10:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    arg4 = "Class declares ";
                    ((api.java.lang.StringBuilder) oA2).append(arg4);
                    iA3 = ((api.java.util.List) o0).size();
                    ((api.java.lang.StringBuilder) oA2).append(iA3);
                    arg4 = " type parameters, but ";
                    ((api.java.lang.StringBuilder) oA2).append(arg4);
                    iA1 = ((api.java.util.List) arg2).size();
                    ((api.java.lang.StringBuilder) oA2).append(iA1);
                    arg2 = " were provided.";
                    ((api.java.lang.StringBuilder) oA2).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 11:
                    arg2 = api.L6.F.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    arg4 = "Cannot create type for an unsupported classifier: ";
                    ((api.java.lang.StringBuilder) oA2).append(arg4);
                    ((api.java.lang.StringBuilder) oA2).append$2(arg1);
                    arg4 = " (";
                    ((api.java.lang.StringBuilder) oA2).append(arg4);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    ((api.java.lang.StringBuilder) oA2).append$2(arg1);
                    iA0 = 41;
                    ((api.java.lang.StringBuilder) oA2).append$2(iA0);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.L6.F) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** c(LI6/d;Ljava/util/List;ZLjava/util/List;ILjava/lang/Object;)LI6/n; */
    public static Object c(Object arg1, Object arg2, int arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object oA2 = null;
        int iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg5 & 1;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.n6.q.m();
                case 2:
                    iA5 = arg5 & 2;
                    if (iA5 == 0) { block = 4; continue; }
                case 3:
                    arg3 = 0;
                    oA2 = null;
                case 4:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    arg4 = api.n6.q.m();
                case 6:
                    arg1 = api.J6.e.b(arg1, arg2, arg3, arg4);
                    return arg1;
            }
        }
    }
}

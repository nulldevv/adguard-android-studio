package lowered.I6;

/** I6.u */
public final class u {

    /** a(LI6/n;Z)Ljava/lang/reflect/Type; */
    public static Object a(Object arg1, int arg2) throws Throwable {
        arg1 = api.I6.u.c(arg1, arg2);
        return arg1;
    }

    /** b(Ljava/lang/reflect/Type;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = api.I6.u.h(arg1);
        return arg1;
    }

    /** c(LI6/n;Z)Ljava/lang/reflect/Type; */
    public static Object c(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I6.n) arg1).e();
                    i1 = (o0 instanceof api.I6.o ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.I6.t.$allocate();
                    o0 = bridge.Runtime.cast(o0, api.I6.o.class);
                    ((api.I6.t) arg1).$init(o0);
                    return arg1;
                case 2:
                    i1 = (o0 instanceof api.kotlin.reflect.KClass ? 1 : 0);
                    if (i1 == 0) { block = 27; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.kotlin.reflect.KClass.class);
                    if (arg2 == 0) { block = 5; continue; }
                case 4:
                    oA1 = api.A6.a.c(o0);
                    block = 6; continue;
                case 5:
                    oA1 = api.A6.a.b(o0);
                case 6:
                    o0 = ((api.I6.n) arg1).getArguments();
                    i1 = ((api.java.util.List) o0).isEmpty();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    return oA1;
                case 8:
                    i1 = ((api.java.lang.Class) oA1).isArray();
                    if (i1 == 0) { block = 26; continue; }
                case 9:
                    o1 = ((api.java.lang.Class) oA1).getComponentType();
                    i1 = ((api.java.lang.Class) o1).isPrimitive();
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    return oA1;
                case 11:
                    o0 = api.n6.q.O0(o0);
                    o0 = bridge.Runtime.cast(o0, api.I6.p.class);
                    if (o0 == null) { block = 25; continue; }
                case 12:
                    arg1 = ((api.I6.p) o0).a();
                    o0 = ((api.I6.p) o0).b();
                    i1 = -1;
                    if (arg1 != null) { block = 14; continue; }
                case 13:
                    iA0 = i1;
                    block = 15; continue;
                case 14:
                    o2 = api.I6.u$a.a;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o2)[iA0];
                case 15:
                    if (iA0 == i1) { block = 24; continue; }
                case 16:
                    i1 = 1;
                    if (iA0 == i1) { block = 24; continue; }
                case 17:
                    i2 = 2;
                    if (iA0 == i2) { block = 21; continue; }
                case 18:
                    i2 = 3;
                    if (iA0 != i2) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
                case 21:
                    api.kotlin.jvm.internal.p.c(o0);
                    iA0 = 0;
                    arg1 = null;
                    i2 = 0;
                    o2 = null;
                    arg1 = api.I6.u.d(o0, iA0, i1, o2);
                    i0 = (arg1 instanceof api.java.lang.Class ? 1 : 0);
                    if (i0 == 0) { block = 23; continue; }
                case 22:
                    block = 24; continue;
                case 23:
                    oA1 = api.I6.a.$allocate();
                    ((api.I6.a) oA1).$init(arg1);
                case 24:
                    return oA1;
                case 25:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "kotlin.Array must have exactly one type argument: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(arg1);
                    throw (Throwable) oA1;
                case 26:
                    arg1 = api.I6.u.e(oA1, o0);
                    return arg1;
                case 27:
                    oA1 = api.java.lang.UnsupportedOperationException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unsupported type classifier: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.UnsupportedOperationException) oA1).$init(arg1);
                    throw (Throwable) oA1;
            }
        }
    }

    /** d(LI6/n;ZILjava/lang/Object;)Ljava/lang/reflect/Type; */
    public static Object d(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 0;
                    oA1 = null;
                case 2:
                    arg1 = api.I6.u.c(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** e(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Type; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Class) arg1).getDeclaringClass();
                    i1 = 10;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = api.n6.q.x(arg2, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.I6.p.class);
                    o1 = api.I6.u.g(o1);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 2; continue;
                case 4:
                    arg2 = api.I6.s.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.I6.s) arg2).$init(arg1, o1, o0);
                    return arg2;
                case 5:
                    i2 = ((api.java.lang.Class) arg1).getModifiers();
                    i2 = api.java.lang.reflect.Modifier.isStatic(i2);
                    if (i2 == 0) { block = 10; continue; }
                case 6:
                    o2 = api.java.util.ArrayList.$allocate();
                    i1 = api.n6.q.x(arg2, i1);
                    ((api.java.util.ArrayList) o2).$init(i1);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 7:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.I6.p.class);
                    o1 = api.I6.u.g(o1);
                    ((api.java.util.Collection) o2).add(o1);
                    block = 7; continue;
                case 9:
                    arg2 = api.I6.s.$allocate();
                    ((api.I6.s) arg2).$init(arg1, o0, o2);
                    return arg2;
                case 10:
                    o2 = ((api.java.lang.Class) arg1).getTypeParameters();
                    i2 = java.lang.reflect.Array.getLength(o2);
                    i3 = ((api.java.util.List) arg2).size();
                    o3 = ((api.java.util.List) arg2).subList(i2, i3);
                    o0 = api.I6.u.e(o0, o3);
                    i3 = 0;
                    o3 = null;
                    arg2 = ((api.java.util.List) arg2).subList(i3, i2);
                    o2 = api.java.util.ArrayList.$allocate();
                    i1 = api.n6.q.x(arg2, i1);
                    ((api.java.util.ArrayList) o2).$init(i1);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 11:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.I6.p.class);
                    o1 = api.I6.u.g(o1);
                    ((api.java.util.Collection) o2).add(o1);
                    block = 11; continue;
                case 13:
                    arg2 = api.I6.s.$allocate();
                    ((api.I6.s) arg2).$init(arg1, o0, o2);
                    return arg2;
            }
        }
    }

    /** f(LI6/n;)Ljava/lang/reflect/Type; */
    public static Object f(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = (arg1 instanceof api.kotlin.jvm.internal.q ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.kotlin.jvm.internal.q.class);
                    o0 = ((api.kotlin.jvm.internal.q) o0).q();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    return o0;
                case 3:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    arg1 = api.I6.u.d(arg1, i2, i0, o1);
                    return arg1;
            }
        }
    }

    /** g(LI6/p;)Ljava/lang/reflect/Type; */
    public static Object g(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I6.p) arg1).d();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.I6.v.j;
                    arg1 = ((api.I6.v$a) arg1).a();
                    return arg1;
                case 2:
                    arg1 = ((api.I6.p) arg1).c();
                    api.kotlin.jvm.internal.p.c(arg1);
                    o1 = api.I6.u$a.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == i2) { block = 8; continue; }
                case 3:
                    i3 = 2;
                    if (i0 == i3) { block = 7; continue; }
                case 4:
                    i3 = 3;
                    if (i0 != i3) { block = 6; continue; }
                case 5:
                    o0 = api.I6.v.$allocate();
                    arg1 = api.I6.u.c(arg1, i2);
                    ((api.I6.v) o0).$init(arg1, o1);
                    block = 9; continue;
                case 6:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
                case 7:
                    o0 = api.I6.u.c(arg1, i2);
                    block = 9; continue;
                case 8:
                    o0 = api.I6.v.$allocate();
                    arg1 = api.I6.u.c(arg1, i2);
                    ((api.I6.v) o0).$init(o1, arg1);
                case 9:
                    return o0;
            }
        }
    }

    /** h(Ljava/lang/reflect/Type;)Ljava/lang/String; */
    public static Object h(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.lang.Class ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Class.class);
                    i1 = ((api.java.lang.Class) o0).isArray();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.I6.u$b.e;
                    arg1 = api.U7.k.i(arg1, o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = api.U7.k.x(arg1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Class.class);
                    o1 = ((api.java.lang.Class) o1).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "[]";
                    iA0 = api.U7.k.m(arg1);
                    arg1 = api.V7.o.A(o1, iA0);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 4; continue;
                case 3:
                    arg1 = ((api.java.lang.Class) o0).getName();
                case 4:
                    api.kotlin.jvm.internal.p.c(arg1);
                    block = 6; continue;
                case 5:
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                case 6:
                    return arg1;
            }
        }
    }
}

package lowered.M6;

/** M6.j$b */
public final class j$b {
    /** Ljava/lang/reflect/Method; */
    public Object a;
    /** Ljava/lang/reflect/Method; */
    public Object b;
    /** Ljava/util/List; */
    public Object c;
    /** Ljava/util/List; */
    public Object d;
    /** Ljava/util/List; */
    public Object e;

    /** <init>(LR6/y;LL6/n;Ljava/lang/String;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "descriptor";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "container";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "constructorDesc";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    o0 = "originalParameters";
                    api.kotlin.jvm.internal.p.f(arg4, o0);
                    ((api.java.lang.Object) self).$init();
                    o0 = "constructor-impl";
                    o0 = ((api.L6.n) arg2).A(o0, arg3);
                    api.kotlin.jvm.internal.p.c(o0);
                    ((api.M6.j$b) self).a = o0;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "V";
                    arg3 = api.V7.o.u0(arg3, o1);
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    arg3 = ((api.kotlin.jvm.internal.e) arg2).i();
                    arg3 = api.X6.d.b(arg3);
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    arg3 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "box-impl";
                    arg2 = ((api.L6.n) arg2).A(o0, arg3);
                    api.kotlin.jvm.internal.p.c(arg2);
                    ((api.M6.j$b) self).b = arg2;
                    arg2 = api.java.util.ArrayList.$allocate();
                    iA3 = 10;
                    i0 = api.n6.q.x(arg4, iA3);
                    ((api.java.util.ArrayList) arg2).$init(i0);
                    o0 = ((api.java.lang.Iterable) arg4).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.R6.S.class);
                    o1 = ((api.R6.j0) o1).getType();
                    o2 = "getType(...)";
                    api.kotlin.jvm.internal.p.e(o1, o2);
                    o1 = api.I7.p0.a(o1);
                    o1 = api.M6.k.c(o1, arg1);
                    ((api.java.util.Collection) arg2).add(o1);
                    block = 1; continue;
                case 3:
                    ((api.M6.j$b) self).c = arg2;
                    arg1 = api.java.util.ArrayList.$allocate();
                    iA2 = api.n6.q.x(arg4, iA3);
                    ((api.java.util.ArrayList) arg1).$init(iA2);
                    arg2 = ((api.java.lang.Iterable) arg4).iterator();
                    iA4 = 0;
                    arg4 = null;
                case 4:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 13; continue; }
                case 5:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    i1 = iA4 + 1;
                    if (iA4 >= 0) { block = 7; continue; }
                case 6:
                    api.n6.q.w();
                case 7:
                    o0 = bridge.Runtime.cast(o0, api.R6.S.class);
                    o0 = ((api.R6.j0) o0).getType();
                    o0 = ((api.I7.G) o0).J0();
                    o0 = ((api.I7.h0) o0).q();
                    o2 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor";
                    api.kotlin.jvm.internal.p.d(o0, o2);
                    o0 = bridge.Runtime.cast(o0, api.R6.e.class);
                    o2 = ((api.M6.j$b) self).c;
                    arg4 = ((api.java.util.List) o2).get(iA4);
                    arg4 = bridge.Runtime.cast(arg4, api.java.util.List.class);
                    if (arg4 == null) { block = 11; continue; }
                case 8:
                    o0 = api.java.util.ArrayList.$allocate();
                    i2 = api.n6.q.x(arg4, iA3);
                    ((api.java.util.ArrayList) o0).$init(i2);
                    arg4 = ((api.java.lang.Iterable) arg4).iterator();
                case 9:
                    i2 = ((api.java.util.Iterator) arg4).hasNext();
                    if (i2 == 0) { block = 12; continue; }
                case 10:
                    o2 = ((api.java.util.Iterator) arg4).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.reflect.Method.class);
                    o2 = ((api.java.lang.reflect.Method) o2).getReturnType();
                    ((api.java.util.Collection) o0).add(o2);
                    block = 9; continue;
                case 11:
                    arg4 = api.L6.N.s(o0);
                    api.kotlin.jvm.internal.p.c(arg4);
                    o0 = api.n6.q.e(arg4);
                case 12:
                    ((api.java.util.Collection) arg1).add(o0);
                    iA4 = i1;
                    block = 4; continue;
                case 13:
                    ((api.M6.j$b) self).d = arg1;
                    arg1 = api.n6.q.z(arg1);
                    ((api.M6.j$b) self).e = arg1;
                    return;
            }
        }
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M6.j$b) self).e;
        return o0;
    }

    /** b()Ljava/lang/Void; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** c()Ljava/util/List; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M6.j$b) self).d;
        return o0;
    }

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "args";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.M6.j$b) self).c;
                    arg1 = api.n6.i.I0(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 8; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.m6.n.class);
                    o3 = ((api.m6.n) o1).a();
                    o1 = ((api.m6.n) o1).b();
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    if (o1 == null) { block = 6; continue; }
                case 3:
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i5 = api.n6.q.x(o1, i5);
                    ((api.java.util.ArrayList) o4).$init(i5);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 4:
                    i5 = ((api.java.util.Iterator) o1).hasNext();
                    if (i5 == 0) { block = 7; continue; }
                case 5:
                    o5 = ((api.java.util.Iterator) o1).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.reflect.Method.class);
                    o5 = ((api.java.lang.reflect.Method) o5).invoke(o3, o2);
                    ((api.java.util.Collection) o4).add(o5);
                    block = 4; continue;
                case 6:
                    o4 = api.n6.q.e(o3);
                case 7:
                    api.n6.q.C(o0, o4);
                    block = 1; continue;
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    arg1 = new api.java.lang.Object[iA1];
                    arg1 = ((api.java.util.Collection) o0).toArray(arg1);
                    o0 = ((api.M6.j$b) self).a;
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    o1 = api.java.util.Arrays.copyOf$2(arg1, i1);
                    ((api.java.lang.reflect.Method) o0).invoke(o2, o1);
                    o0 = ((api.M6.j$b) self).b;
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    arg1 = api.java.util.Arrays.copyOf$2(arg1, i1);
                    arg1 = ((api.java.lang.reflect.Method) o0).invoke(o2, arg1);
                    return arg1;
            }
        }
    }

    /** getMember()Ljava/lang/reflect/Member; */
    public static Object getMember(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M6.j$b) self).b();
        o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Member.class);
        return o0;
    }

    /** getReturnType()Ljava/lang/reflect/Type; */
    public static Object getReturnType(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M6.j$b) self).b;
        o0 = ((api.java.lang.reflect.Method) o0).getReturnType();
        o1 = "getReturnType(...)";
        api.kotlin.jvm.internal.p.e(o0, o1);
        return o0;
    }
}

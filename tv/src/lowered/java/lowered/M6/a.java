package lowered.M6;

/** M6.a */
public final class a {
    /** Ljava/lang/Class; */
    public Object a;
    /** Ljava/util/List; */
    public Object b;
    /** LM6/a$a; */
    public Object c;
    /** Ljava/util/List; */
    public Object d;
    /** Ljava/util/List; */
    public Object e;
    /** Ljava/util/List; */
    public Object f;
    /** Ljava/util/List; */
    public Object g;

    /** <init>(Ljava/lang/Class;Ljava/util/List;LM6/a$a;LM6/a$b;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0, iA3 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "jClass";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "parameterNames";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "callMode";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    o0 = "origin";
                    api.kotlin.jvm.internal.p.f(arg4, o0);
                    o0 = "methods";
                    api.kotlin.jvm.internal.p.f(arg5, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.M6.a) self).a = arg1;
                    ((api.M6.a) self).b = arg2;
                    ((api.M6.a) self).c = arg3;
                    ((api.M6.a) self).d = arg5;
                    arg1 = api.java.util.ArrayList.$allocate();
                    iA2 = 10;
                    iA3 = api.n6.q.x(arg5, iA2);
                    ((api.java.util.ArrayList) arg1).$init(iA3);
                    arg3 = ((api.java.lang.Iterable) arg5).iterator();
                case 1:
                    iA5 = ((api.java.util.Iterator) arg3).hasNext();
                    if (iA5 == 0) { block = 3; continue; }
                case 2:
                    arg5 = ((api.java.util.Iterator) arg3).next();
                    arg5 = bridge.Runtime.cast(arg5, api.java.lang.reflect.Method.class);
                    arg5 = ((api.java.lang.reflect.Method) arg5).getGenericReturnType();
                    ((api.java.util.Collection) arg1).add(arg5);
                    block = 1; continue;
                case 3:
                    ((api.M6.a) self).e = arg1;
                    arg1 = ((api.M6.a) self).d;
                    arg3 = api.java.util.ArrayList.$allocate();
                    iA5 = api.n6.q.x(arg1, iA2);
                    ((api.java.util.ArrayList) arg3).$init(iA5);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 4:
                    iA5 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA5 == 0) { block = 9; continue; }
                case 5:
                    arg5 = ((api.java.util.Iterator) arg1).next();
                    arg5 = bridge.Runtime.cast(arg5, api.java.lang.reflect.Method.class);
                    arg5 = ((api.java.lang.reflect.Method) arg5).getReturnType();
                    api.kotlin.jvm.internal.p.c(arg5);
                    o0 = api.X6.d.f(arg5);
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg5 = o0;
                case 8:
                    ((api.java.util.Collection) arg3).add(arg5);
                    block = 4; continue;
                case 9:
                    ((api.M6.a) self).f = arg3;
                    arg1 = ((api.M6.a) self).d;
                    arg3 = api.java.util.ArrayList.$allocate();
                    iA2 = api.n6.q.x(arg1, iA2);
                    ((api.java.util.ArrayList) arg3).$init(iA2);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 10:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 12; continue; }
                case 11:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.reflect.Method.class);
                    arg2 = ((api.java.lang.reflect.Method) arg2).getDefaultValue();
                    ((api.java.util.Collection) arg3).add(arg2);
                    block = 10; continue;
                case 12:
                    ((api.M6.a) self).g = arg3;
                    arg1 = ((api.M6.a) self).c;
                    arg2 = api.M6.a$a.POSITIONAL_CALL;
                    if (arg1 != arg2) { block = 17; continue; }
                case 13:
                    arg1 = api.M6.a$b.JAVA;
                    if (arg4 != arg1) { block = 17; continue; }
                case 14:
                    arg1 = ((api.M6.a) self).b;
                    arg2 = "value";
                    arg1 = api.n6.q.E0(arg1, arg2);
                    iA1 = ((api.java.util.Collection) arg1).isEmpty();
                    iA1 = iA1 ^ 1;
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Positional call of a Java annotation constructor is allowed only if there are no parameters or one parameter named \"value\". This restriction exists because Java annotations (in contrast to Kotlin)do not impose any order on their arguments. Use KCallable#callBy instead.";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 17:
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/Class;Ljava/util/List;LM6/a$a;LM6/a$b;Ljava/util/List;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA6 = null;
        int i0 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg6 = arg6 & 16;
                    if (arg6 == 0) { block = 4; continue; }
                case 1:
                    arg5 = api.java.util.ArrayList.$allocate();
                    arg6 = 10;
                    arg6 = api.n6.q.x(arg2, arg6);
                    ((api.java.util.ArrayList) arg5).$init(arg6);
                    oA6 = ((api.java.lang.Iterable) arg2).iterator();
                case 2:
                    iA7 = ((api.java.util.Iterator) oA6).hasNext();
                    if (iA7 == 0) { block = 4; continue; }
                case 3:
                    arg7 = ((api.java.util.Iterator) oA6).next();
                    arg7 = bridge.Runtime.cast(arg7, api.java.lang.String.class);
                    i0 = 0;
                    o0 = null;
                    arg7 = ((api.java.lang.Class) arg1).getDeclaredMethod(arg7, o0);
                    ((api.java.util.Collection) arg5).add(arg7);
                    block = 2; continue;
                case 4:
                    o5 = arg5;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    ((api.M6.a) o0).$init(o1, o2, o3, o4, o5);
                    return;
            }
        }
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M6.a) self).e;
        return o0;
    }

    /** b([Ljava/lang/Object;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        api.M6.e$a.a(self, arg1);
        return;
    }

    /** c()Ljava/lang/Void; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "args";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.M6.a) self).b(arg1);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i2 >= i1) { block = 9; continue; }
                case 2:
                    o4 = ((Object[]) arg1)[i2];
                    i5 = i3 + 1;
                    if (o4 != null) { block = 5; continue; }
                case 3:
                    o6 = ((api.M6.a) self).c;
                    o7 = api.M6.a$a.CALL_BY_NAME;
                    if (o6 != o7) { block = 5; continue; }
                case 4:
                    o4 = ((api.M6.a) self).g;
                    o4 = ((api.java.util.List) o4).get(i3);
                    block = 6; continue;
                case 5:
                    o6 = ((api.M6.a) self).f;
                    o6 = ((api.java.util.List) o6).get(i3);
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Class.class);
                    o4 = api.M6.c.b(o4, o6);
                case 6:
                    if (o4 == null) { block = 8; continue; }
                case 7:
                    ((api.java.util.Collection) o0).add(o4);
                    i2 = i2 + 1;
                    i3 = i5;
                    block = 1; continue;
                case 8:
                    arg1 = ((api.M6.a) self).b;
                    arg1 = ((api.java.util.List) arg1).get(i3);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    o0 = ((api.M6.a) self).f;
                    o0 = ((api.java.util.List) o0).get(i3);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Class.class);
                    api.M6.c.a(i3, arg1, o0);
                    iA1 = 0;
                    arg1 = null;
                    throw (Throwable) arg1;
                case 9:
                    arg1 = ((api.M6.a) self).a;
                    o1 = ((api.M6.a) self).b;
                    o0 = api.n6.q.h1(o1, o0);
                    o0 = api.n6.L.s(o0);
                    o1 = ((api.M6.a) self).d;
                    arg1 = api.M6.c.d(arg1, o0, o1);
                    return arg1;
            }
        }
    }

    /** getMember()Ljava/lang/reflect/Member; */
    public static Object getMember(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M6.a) self).c();
        o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Member.class);
        return o0;
    }

    /** getReturnType()Ljava/lang/reflect/Type; */
    public static Object getReturnType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M6.a) self).a;
        return o0;
    }
}

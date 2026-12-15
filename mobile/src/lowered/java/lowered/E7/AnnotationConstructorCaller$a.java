package lowered.E7;

/** AnnotationConstructorCaller.kt (E7.a) */
public final class AnnotationConstructorCaller$a {
    /** Ljava/lang/Class; */
    public Object jClass;
    /** Ljava/util/List; */
    public Object parameterNames;
    /** LE7/a$a; */
    public Object callMode;
    /** Ljava/util/List; */
    public Object methods;
    /** Ljava/util/List; */
    public Object parameterTypes;
    /** Ljava/util/List; */
    public Object erasedParameterTypes;
    /** Ljava/util/List; */
    public Object defaultValues;

    /** <init>(Ljava/lang/Class;Ljava/util/List;LE7/a$a;LE7/a$b;Ljava/util/List;)V */
    public static void initialize(Object self, Object jClass, Object parameterNames, Object callMode, Object origin, Object methods) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0, iA3 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "jClass";
                    api.kotlin.jvm.internal.Intrinsics.g(jClass, o0);
                    o0 = "parameterNames";
                    api.kotlin.jvm.internal.Intrinsics.g(parameterNames, o0);
                    o0 = "callMode";
                    api.kotlin.jvm.internal.Intrinsics.g(callMode, o0);
                    o0 = "origin";
                    api.kotlin.jvm.internal.Intrinsics.g(origin, o0);
                    o0 = "methods";
                    api.kotlin.jvm.internal.Intrinsics.g(methods, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.E7.AnnotationConstructorCaller$a) self).jClass = jClass;
                    ((api.E7.AnnotationConstructorCaller$a) self).parameterNames = parameterNames;
                    ((api.E7.AnnotationConstructorCaller$a) self).callMode = callMode;
                    ((api.E7.AnnotationConstructorCaller$a) self).methods = methods;
                    jClass = api.java.util.ArrayList.$allocate();
                    iA2 = 10;
                    iA3 = api.f7.q.x(methods, iA2);
                    ((api.java.util.ArrayList) jClass).$init(iA3);
                    callMode = ((api.java.lang.Iterable) methods).iterator();
                case 1:
                    iA5 = ((api.java.util.Iterator) callMode).hasNext();
                    if (iA5 == 0) { block = 3; continue; }
                case 2:
                    methods = ((api.java.util.Iterator) callMode).next();
                    methods = bridge.Runtime.cast(methods, api.java.lang.reflect.Method.class);
                    methods = ((api.java.lang.reflect.Method) methods).getGenericReturnType();
                    ((api.java.util.Collection) jClass).add(methods);
                    block = 1; continue;
                case 3:
                    ((api.E7.AnnotationConstructorCaller$a) self).parameterTypes = jClass;
                    jClass = ((api.E7.AnnotationConstructorCaller$a) self).methods;
                    callMode = api.java.util.ArrayList.$allocate();
                    iA5 = api.f7.q.x(jClass, iA2);
                    ((api.java.util.ArrayList) callMode).$init(iA5);
                    jClass = ((api.java.lang.Iterable) jClass).iterator();
                case 4:
                    iA5 = ((api.java.util.Iterator) jClass).hasNext();
                    if (iA5 == 0) { block = 9; continue; }
                case 5:
                    methods = ((api.java.util.Iterator) jClass).next();
                    methods = bridge.Runtime.cast(methods, api.java.lang.reflect.Method.class);
                    methods = ((api.java.lang.reflect.Method) methods).getReturnType();
                    api.kotlin.jvm.internal.Intrinsics.d(methods);
                    o0 = api.P7.d.f(methods);
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    methods = o0;
                case 8:
                    ((api.java.util.Collection) callMode).add(methods);
                    block = 4; continue;
                case 9:
                    ((api.E7.AnnotationConstructorCaller$a) self).erasedParameterTypes = callMode;
                    jClass = ((api.E7.AnnotationConstructorCaller$a) self).methods;
                    callMode = api.java.util.ArrayList.$allocate();
                    iA2 = api.f7.q.x(jClass, iA2);
                    ((api.java.util.ArrayList) callMode).$init(iA2);
                    jClass = ((api.java.lang.Iterable) jClass).iterator();
                case 10:
                    iA2 = ((api.java.util.Iterator) jClass).hasNext();
                    if (iA2 == 0) { block = 12; continue; }
                case 11:
                    parameterNames = ((api.java.util.Iterator) jClass).next();
                    parameterNames = bridge.Runtime.cast(parameterNames, api.java.lang.reflect.Method.class);
                    parameterNames = ((api.java.lang.reflect.Method) parameterNames).getDefaultValue();
                    ((api.java.util.Collection) callMode).add(parameterNames);
                    block = 10; continue;
                case 12:
                    ((api.E7.AnnotationConstructorCaller$a) self).defaultValues = callMode;
                    jClass = ((api.E7.AnnotationConstructorCaller$a) self).callMode;
                    parameterNames = api.E7.AnnotationConstructorCaller$a$a$a.POSITIONAL_CALL;
                    if (jClass != parameterNames) { block = 17; continue; }
                case 13:
                    jClass = api.E7.AnnotationConstructorCaller$b$a$b.JAVA;
                    if (origin != jClass) { block = 17; continue; }
                case 14:
                    jClass = ((api.E7.AnnotationConstructorCaller$a) self).parameterNames;
                    parameterNames = "value";
                    jClass = api.f7.q.E0(jClass, parameterNames);
                    iA1 = ((api.java.util.Collection) jClass).isEmpty();
                    iA1 = iA1 ^ 1;
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    jClass = api.java.lang.UnsupportedOperationException.$allocate();
                    parameterNames = "Positional call of a Java annotation constructor is allowed only if there are no parameters or one parameter named \"value\". This restriction exists because Java annotations (in contrast to Kotlin)do not impose any order on their arguments. Use KCallable#callBy instead.";
                    ((api.java.lang.UnsupportedOperationException) jClass).$init(parameterNames);
                    throw (Throwable) jClass;
                case 17:
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/Class;Ljava/util/List;LE7/a$a;LE7/a$b;Ljava/util/List;ILkotlin/jvm/internal/h;)V */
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
                    arg6 = api.f7.q.x(arg2, arg6);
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
                    ((api.E7.AnnotationConstructorCaller$a) o0).$init(o1, o2, o3, o4, o5);
                    return;
            }
        }
    }

    /** a()Ljava/util/List; */
    public static Object getParameterTypes(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E7.AnnotationConstructorCaller$a) self).parameterTypes;
        return o0;
    }

    /** b([Ljava/lang/Object;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        api.E7.Caller$a.a(self, arg1);
        return;
    }

    /** c()Ljava/lang/Void; */
    public static Object getMember2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call(Object self, Object args) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "args";
                    api.kotlin.jvm.internal.Intrinsics.g(args, o0);
                    ((api.E7.AnnotationConstructorCaller$a) self).b(args);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = java.lang.reflect.Array.getLength(args);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    i1 = java.lang.reflect.Array.getLength(args);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i2 >= i1) { block = 9; continue; }
                case 2:
                    o4 = ((Object[]) args)[i2];
                    i5 = i3 + 1;
                    if (o4 != null) { block = 5; continue; }
                case 3:
                    o6 = ((api.E7.AnnotationConstructorCaller$a) self).callMode;
                    o7 = api.E7.AnnotationConstructorCaller$a$a$a.CALL_BY_NAME;
                    if (o6 != o7) { block = 5; continue; }
                case 4:
                    o4 = ((api.E7.AnnotationConstructorCaller$a) self).defaultValues;
                    o4 = ((api.java.util.List) o4).get(i3);
                    block = 6; continue;
                case 5:
                    o6 = ((api.E7.AnnotationConstructorCaller$a) self).erasedParameterTypes;
                    o6 = ((api.java.util.List) o6).get(i3);
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Class.class);
                    o4 = api.E7.AnnotationConstructorCaller$c.b(o4, o6);
                case 6:
                    if (o4 == null) { block = 8; continue; }
                case 7:
                    ((api.java.util.Collection) o0).add(o4);
                    i2 = i2 + 1;
                    i3 = i5;
                    block = 1; continue;
                case 8:
                    args = ((api.E7.AnnotationConstructorCaller$a) self).parameterNames;
                    args = ((api.java.util.List) args).get(i3);
                    args = bridge.Runtime.cast(args, api.java.lang.String.class);
                    o0 = ((api.E7.AnnotationConstructorCaller$a) self).erasedParameterTypes;
                    o0 = ((api.java.util.List) o0).get(i3);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Class.class);
                    api.E7.AnnotationConstructorCaller$c.a(i3, args, o0);
                    iA1 = 0;
                    args = null;
                    throw (Throwable) args;
                case 9:
                    args = ((api.E7.AnnotationConstructorCaller$a) self).jClass;
                    o1 = ((api.E7.AnnotationConstructorCaller$a) self).parameterNames;
                    o0 = api.f7.q.h1(o1, o0);
                    o0 = api.f7.L.s(o0);
                    o1 = ((api.E7.AnnotationConstructorCaller$a) self).methods;
                    args = api.E7.AnnotationConstructorCaller$c.d(args, o0, o1);
                    return args;
            }
        }
    }

    /** getMember()Ljava/lang/reflect/Member; */
    public static Object getMember(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E7.AnnotationConstructorCaller$a) self).getMember();
        o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Member.class);
        return o0;
    }

    /** getReturnType()Ljava/lang/reflect/Type; */
    public static Object getReturnType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E7.AnnotationConstructorCaller$a) self).jClass;
        return o0;
    }
}

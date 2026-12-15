package lowered.L6;

/** KCallableImpl.kt (L6.j) */
public abstract class KCallableImpl {
    /** LL6/H$a; */
    public Object _annotations;
    /** LL6/H$a; */
    public Object _parameters;
    /** LL6/H$a; */
    public Object _returnType;
    /** LL6/H$a; */
    public Object _typeParameters;
    /** LL6/H$a; */
    public Object _absentArguments;
    /** Lm6/g; */
    public Object parametersNeedMFVCFlattening;

    /** C()LM6/e; */
    public abstract Object getCaller();

    /** D()LL6/n; */
    public abstract Object getContainer();

    /** E()LM6/e; */
    public abstract Object getDefaultCaller();

    /** F()LR6/b; */
    public abstract Object F();

    /** I()Z */
    public abstract boolean isBound();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.L6.KCallableImpl$b.$allocate();
        ((api.L6.KCallableImpl$b) o0).$init(self);
        o0 = api.L6.ReflectProperties.b(o0);
        o1 = "lazySoft(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        ((api.L6.KCallableImpl) self)._annotations = o0;
        o0 = api.L6.KCallableImpl$c.$allocate();
        ((api.L6.KCallableImpl$c) o0).$init(self);
        o0 = api.L6.ReflectProperties.b(o0);
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        ((api.L6.KCallableImpl) self)._parameters = o0;
        o0 = api.L6.KCallableImpl$d.$allocate();
        ((api.L6.KCallableImpl$d) o0).$init(self);
        o0 = api.L6.ReflectProperties.b(o0);
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        ((api.L6.KCallableImpl) self)._returnType = o0;
        o0 = api.L6.KCallableImpl$e.$allocate();
        ((api.L6.KCallableImpl$e) o0).$init(self);
        o0 = api.L6.ReflectProperties.b(o0);
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        ((api.L6.KCallableImpl) self)._typeParameters = o0;
        o0 = api.L6.KCallableImpl$a.$allocate();
        ((api.L6.KCallableImpl$a) o0).$init(self);
        o0 = api.L6.ReflectProperties.b(o0);
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        ((api.L6.KCallableImpl) self)._absentArguments = o0;
        o0 = api.m6.Lazy$k.PUBLICATION;
        o1 = api.L6.KCallableImpl$f.$allocate();
        ((api.L6.KCallableImpl$f) o1).$init(self);
        o0 = api.m6.h.b(o0, o1);
        ((api.L6.KCallableImpl) self).parametersNeedMFVCFlattening = o0;
        return;
    }

    /** t(LL6/j;LI6/n;)Ljava/lang/Object; */
    public static Object t(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.L6.KCallableImpl) arg1).z(arg2);
        return arg1;
    }

    /** u(LL6/j;)Ljava/lang/reflect/Type; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.L6.KCallableImpl) arg1).A();
        return arg1;
    }

    /** v(LL6/j;LI6/j;)I */
    public static int v(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.L6.KCallableImpl) arg1).G(arg2);
        return iA0;
    }

    /** w(LL6/j;)Lm6/g; */
    public static Object w(Object arg1) throws Throwable {
        arg1 = ((api.L6.KCallableImpl) arg1).parametersNeedMFVCFlattening;
        return arg1;
    }

    /** A()Ljava/lang/reflect/Type; */
    public static Object A(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.I6.KCallable) self).isSuspend();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 14; continue; }
                case 1:
                    o0 = ((api.L6.KCallableImpl) self).getCaller();
                    o0 = ((api.M6.Caller$e) o0).a();
                    o0 = api.n6.q.z0(o0);
                    i2 = (o0 instanceof api.java.lang.reflect.ParameterizedType ? 1 : 0);
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.ParameterizedType.class);
                    block = 4; continue;
                case 3:
                    o0 = o1;
                case 4:
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o2 = ((api.java.lang.reflect.ParameterizedType) o0).getRawType();
                    block = 7; continue;
                case 6:
                    o2 = o1;
                case 7:
                    o3 = api.r6.Continuation$d.class;
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, o3);
                    if (i2 == 0) { block = 14; continue; }
                case 8:
                    o0 = ((api.java.lang.reflect.ParameterizedType) o0).getActualTypeArguments();
                    o2 = "getActualTypeArguments(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o2);
                    o0 = api.n6.i.h0(o0);
                    i2 = (o0 instanceof api.java.lang.reflect.WildcardType ? 1 : 0);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.WildcardType.class);
                    block = 11; continue;
                case 10:
                    o0 = o1;
                case 11:
                    if (o0 == null) { block = 14; continue; }
                case 12:
                    o0 = ((api.java.lang.reflect.WildcardType) o0).getLowerBounds();
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o0 = api.n6.i.I(o0);
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.java.lang.reflect.Type.class);
                case 14:
                    return o1;
            }
        }
    }

    /** B()[Ljava/lang/Object; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KCallableImpl) self)._absentArguments;
        o0 = ((api.L6.ReflectProperties$a) o0).invoke();
        o0 = bridge.Runtime.cast(o0, api.java.lang.Object[].class);
        o0 = ((api.java.lang.Object) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.java.lang.Object[].class);
        return o0;
    }

    /** G(LI6/j;)I */
    public static int G(Object self, Object parameter) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L6.KCallableImpl) self).parametersNeedMFVCFlattening;
                    o0 = ((api.m6.Lazy$g) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.I6.KParameter) parameter).getType();
                    i0 = api.L6.N.getNeedsMultiFieldValueClassFlattening(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    parameter = ((api.I6.KParameter) parameter).getType();
                    o0 = "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl";
                    api.kotlin.jvm.internal.Intrinsics.d(parameter, o0);
                    parameter = bridge.Runtime.cast(parameter, api.L6.KTypeImpl.class);
                    parameter = ((api.L6.KTypeImpl) parameter).n();
                    parameter = api.I7.TypeSubstitution$p0.a(parameter);
                    parameter = api.M6.ValueClassAwareCaller$k.m(parameter);
                    api.kotlin.jvm.internal.Intrinsics.c(parameter);
                    iA1 = ((api.java.util.List) parameter).size();
                    block = 4; continue;
                case 3:
                    iA1 = 1;
                case 4:
                    return iA1;
                case 5:
                    parameter = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Check if parametersNeedMFVCFlattening is true before";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) parameter).$init(o0);
                    throw (Throwable) parameter;
            }
        }
    }

    /** H()Z */
    public static int isAnnotationConstructor(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I6.KCallable) self).getName();
                    o1 = "<init>";
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.L6.KCallableImpl) self).getContainer();
                    o0 = ((api.kotlin.jvm.internal.ClassBasedDeclarationContainer) o0).i();
                    i0 = ((api.java.lang.Class) o0).isAnnotation();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call(Object self, Object args) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "args";
                    api.kotlin.jvm.internal.Intrinsics.f(args, o0);
                case 1:
                    try {
                        o0 = ((api.L6.KCallableImpl) self).getCaller();
                        args = ((api.M6.Caller$e) o0).call(args);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return args;
                case 3:
                    args = caughtError;
                    o0 = api.J6.a.$allocate();
                    ((api.J6.a) o0).$init(args);
                    throw (Throwable) o0;
            }
        }
    }

    /** callBy(Ljava/util/Map;)Ljava/lang/Object; */
    public static Object callBy(Object self, Object args) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "args";
                    api.kotlin.jvm.internal.Intrinsics.f(args, o0);
                    i0 = ((api.L6.KCallableImpl) self).isAnnotationConstructor();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    args = ((api.L6.KCallableImpl) self).x(args);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                    args = ((api.L6.KCallableImpl) self).y(args, o0);
                case 3:
                    return args;
            }
        }
    }

    /** getAnnotations()Ljava/util/List; */
    public static Object getAnnotations(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L6.KCallableImpl) self)._annotations;
        o0 = ((api.L6.ReflectProperties$a) o0).invoke();
        o1 = "invoke(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** getParameters()Ljava/util/List; */
    public static Object getParameters(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L6.KCallableImpl) self)._parameters;
        o0 = ((api.L6.ReflectProperties$a) o0).invoke();
        o1 = "invoke(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** getReturnType()LI6/n; */
    public static Object getReturnType(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L6.KCallableImpl) self)._returnType;
        o0 = ((api.L6.ReflectProperties$a) o0).invoke();
        o1 = "invoke(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.I6.KType.class);
        return o0;
    }

    /** getTypeParameters()Ljava/util/List; */
    public static Object getTypeParameters(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L6.KCallableImpl) self)._typeParameters;
        o0 = ((api.L6.ReflectProperties$a) o0).invoke();
        o1 = "invoke(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** getVisibility()LI6/r; */
    public static Object getVisibility(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L6.KCallableImpl) self).F();
        o0 = ((api.R6.MemberDescriptor) o0).getVisibility();
        o1 = "getVisibility(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o0 = api.L6.N.t(o0);
        return o0;
    }

    /** isAbstract()Z */
    public static int isAbstract(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L6.KCallableImpl) self).F();
                    o0 = ((api.R6.MemberDescriptor) o0).k();
                    o1 = api.R6.Modality.ABSTRACT;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isFinal()Z */
    public static int isFinal(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L6.KCallableImpl) self).F();
                    o0 = ((api.R6.MemberDescriptor) o0).k();
                    o1 = api.R6.Modality.FINAL;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isOpen()Z */
    public static int isOpen(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L6.KCallableImpl) self).F();
                    o0 = ((api.R6.MemberDescriptor) o0).k();
                    o1 = api.R6.Modality.OPEN;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** x(Ljava/util/Map;)Ljava/lang/Object; */
    public static Object x(Object self, Object args) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L6.KCallableImpl) self).getParameters();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 12; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.I6.KParameter.class);
                    i3 = ((api.java.util.Map) args).containsKey(o2);
                    if (i3 == 0) { block = 6; continue; }
                case 3:
                    o3 = ((api.java.util.Map) args).get(o2);
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    block = 10; continue;
                case 5:
                    args = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Annotation argument value cannot be null (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(o2);
                    i1 = 41;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) args).$init(o0);
                    throw (Throwable) args;
                case 6:
                    i3 = ((api.I6.KParameter) o2).s();
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    i3 = 0;
                    o3 = null;
                    block = 10; continue;
                case 8:
                    i3 = ((api.I6.KParameter) o2).h();
                    if (i3 == 0) { block = 11; continue; }
                case 9:
                    o2 = ((api.I6.KParameter) o2).getType();
                    o3 = ((api.L6.KCallableImpl) self).z(o2);
                case 10:
                    ((api.java.util.Collection) o1).add(o3);
                    block = 1; continue;
                case 11:
                    args = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "No argument provided for a required parameter: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(o2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) args).$init(o0);
                    throw (Throwable) args;
                case 12:
                    args = ((api.L6.KCallableImpl) self).getDefaultCaller();
                    if (args == null) { block = 17; continue; }
                case 13:
                    i0 = 0;
                    o0 = null;
                case 14:
                    try {
                        o0 = new api.java.lang.Object[i0];
                        o0 = ((api.java.util.Collection) o1).toArray(o0);
                        args = ((api.M6.Caller$e) args).call(o0);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    return args;
                case 16:
                    args = caughtError;
                    o0 = api.J6.a.$allocate();
                    ((api.J6.a) o0).$init(args);
                    throw (Throwable) o0;
                case 17:
                    args = api.L6.KotlinReflectionInternalError.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "This callable does not support a default call: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.L6.KCallableImpl) self).F();
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.L6.KotlinReflectionInternalError) args).$init(o0);
                    throw (Throwable) args;
            }
        }
    }

    /** y(Ljava/util/Map;Lr6/d;)Ljava/lang/Object; */
    public static Object y(Object self, Object args, Object continuationArgument) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o6 = null, o8 = null, o9 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    o1 = "args";
                    api.kotlin.jvm.internal.Intrinsics.f(args, o1);
                    o1 = ((api.L6.KCallableImpl) self).getParameters();
                    i2 = ((api.java.util.List) o1).isEmpty();
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 7; continue; }
                case 1:
                    try {
                        args = ((api.L6.KCallableImpl) self).getCaller();
                        i1 = ((api.I6.KCallable) self).isSuspend();
                        if (i1 == 0) { block = 3; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        o0 = new api.r6.Continuation$d[i0];
                        ((Object[]) o0)[i3] = continuationArgument;
                        block = 4; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o0 = new api.r6.Continuation$d[i3];
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        args = ((api.M6.Caller$e) args).call(o0);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    return args;
                case 6:
                    args = caughtError;
                    continuationArgument = api.J6.a.$allocate();
                    ((api.J6.a) continuationArgument).$init(args);
                    throw (Throwable) continuationArgument;
                case 7:
                    i2 = ((api.java.util.List) o1).size();
                    i4 = ((api.I6.KCallable) self).isSuspend();
                    i2 = i2 + i4;
                    o4 = ((api.L6.KCallableImpl) self).B();
                    i5 = ((api.I6.KCallable) self).isSuspend();
                    if (i5 == 0) { block = 9; continue; }
                case 8:
                    i5 = ((api.java.util.List) o1).size();
                    ((Object[]) o4)[i5] = continuationArgument;
                case 9:
                    continuationArgument = ((api.L6.KCallableImpl) self).parametersNeedMFVCFlattening;
                    continuationArgument = ((api.m6.Lazy$g) continuationArgument).getValue();
                    continuationArgument = bridge.Runtime.cast(continuationArgument, api.java.lang.Boolean.class);
                    iA2 = ((api.java.lang.Boolean) continuationArgument).booleanValue();
                    o1 = ((api.java.util.List) o1).iterator();
                    i5 = i3;
                case 10:
                    i6 = ((api.java.util.Iterator) o1).hasNext();
                    if (i6 == 0) { block = 27; continue; }
                case 11:
                    o6 = ((api.java.util.Iterator) o1).next();
                    o6 = bridge.Runtime.cast(o6, api.I6.KParameter.class);
                    if (iA2 == 0) { block = 13; continue; }
                case 12:
                    i7 = ((api.L6.KCallableImpl) self).G(o6);
                    block = 14; continue;
                case 13:
                    i7 = i0;
                case 14:
                    i8 = ((api.java.util.Map) args).containsKey(o6);
                    if (i8 == 0) { block = 16; continue; }
                case 15:
                    i8 = ((api.I6.KParameter) o6).f();
                    o9 = ((api.java.util.Map) args).get(o6);
                    ((Object[]) o4)[i8] = o9;
                    block = 24; continue;
                case 16:
                    i8 = ((api.I6.KParameter) o6).s();
                    if (i8 == 0) { block = 23; continue; }
                case 17:
                    o3 = "null cannot be cast to non-null type kotlin.Int";
                    if (iA2 == 0) { block = 21; continue; }
                case 18:
                    i8 = i5 + i7;
                    i9 = i5;
                case 19:
                    if (i9 >= i8) { block = 22; continue; }
                case 20:
                    i10 = i9 / 32;
                    i10 = i10 + i2;
                    o11 = ((Object[]) o4)[i10];
                    api.kotlin.jvm.internal.Intrinsics.d(o11, o3);
                    o11 = bridge.Runtime.cast(o11, api.java.lang.Integer.class);
                    i11 = ((api.java.lang.Integer) o11).intValue();
                    i12 = i9 % 32;
                    i12 = i0 << i12;
                    i11 = i11 | i12;
                    o11 = api.java.lang.Integer.valueOf(i11);
                    ((Object[]) o4)[i10] = o11;
                    i9 = i9 + i0;
                    block = 19; continue;
                case 21:
                    i8 = i5 / 32;
                    i8 = i8 + i2;
                    o9 = ((Object[]) o4)[i8];
                    api.kotlin.jvm.internal.Intrinsics.d(o9, o3);
                    o9 = bridge.Runtime.cast(o9, api.java.lang.Integer.class);
                    i3 = ((api.java.lang.Integer) o9).intValue();
                    i9 = i5 % 32;
                    i9 = i0 << i9;
                    i3 = i3 | i9;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((Object[]) o4)[i8] = o3;
                case 22:
                    i3 = i0;
                    block = 24; continue;
                case 23:
                    i8 = ((api.I6.KParameter) o6).h();
                    if (i8 == 0) { block = 26; continue; }
                case 24:
                    o6 = ((api.I6.KParameter) o6).j();
                    o8 = api.I6.KParameter$a.VALUE;
                    if (o6 != o8) { block = 10; continue; }
                case 25:
                    i5 = i5 + i7;
                    block = 10; continue;
                case 26:
                    args = api.java.lang.IllegalArgumentException.$allocate();
                    continuationArgument = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) continuationArgument).$init();
                    o0 = "No argument provided for a required parameter: ";
                    ((api.java.lang.StringBuilder) continuationArgument).append(o0);
                    ((api.java.lang.StringBuilder) continuationArgument).append$2(o6);
                    continuationArgument = ((api.java.lang.StringBuilder) continuationArgument).$toString();
                    ((api.java.lang.IllegalArgumentException) args).$init(continuationArgument);
                    throw (Throwable) args;
                case 27:
                    if (i3 != 0) { block = 31; continue; }
                case 28:
                    try {
                        args = ((api.L6.KCallableImpl) self).getCaller();
                        continuationArgument = api.java.util.Arrays.copyOf$2(o4, i2);
                        o0 = "copyOf(...)";
                        api.kotlin.jvm.internal.Intrinsics.e(continuationArgument, o0);
                        args = ((api.M6.Caller$e) args).call(continuationArgument);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 29:
                    return args;
                case 30:
                    args = caughtError;
                    continuationArgument = api.J6.a.$allocate();
                    ((api.J6.a) continuationArgument).$init(args);
                    throw (Throwable) continuationArgument;
                case 31:
                    args = ((api.L6.KCallableImpl) self).getDefaultCaller();
                    if (args == null) { block = 35; continue; }
                case 32:
                    try {
                        args = ((api.M6.Caller$e) args).call(o4);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 34; continue;
                    }
                case 33:
                    return args;
                case 34:
                    args = caughtError;
                    continuationArgument = api.J6.a.$allocate();
                    ((api.J6.a) continuationArgument).$init(args);
                    throw (Throwable) continuationArgument;
                case 35:
                    args = api.L6.KotlinReflectionInternalError.$allocate();
                    continuationArgument = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) continuationArgument).$init();
                    o0 = "This callable does not support a default call: ";
                    ((api.java.lang.StringBuilder) continuationArgument).append(o0);
                    o0 = ((api.L6.KCallableImpl) self).F();
                    ((api.java.lang.StringBuilder) continuationArgument).append$2(o0);
                    continuationArgument = ((api.java.lang.StringBuilder) continuationArgument).$toString();
                    ((api.L6.KotlinReflectionInternalError) args).$init(continuationArgument);
                    throw (Throwable) args;
            }
        }
    }

    /** z(LI6/n;)Ljava/lang/Object; */
    public static Object z(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.K6.KTypesJvm.getJvmErasure(arg1);
                    arg1 = api.A6.JvmClassMapping.b(arg1);
                    i0 = ((api.java.lang.Class) arg1).isArray();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.Class) arg1).getComponentType();
                    i0 = 0;
                    o0 = null;
                    arg1 = api.java.lang.reflect.Array.newInstance(arg1, i0);
                    o0 = "run(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    return arg1;
                case 2:
                    o0 = api.L6.KotlinReflectionInternalError.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Cannot instantiate the default empty array of type ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.lang.Class) arg1).getSimpleName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ", because it is not an array type";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.L6.KotlinReflectionInternalError) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }
}

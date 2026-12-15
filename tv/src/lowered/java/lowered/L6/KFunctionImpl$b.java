package lowered.L6;

/** KFunctionImpl.kt (L6.o$b) */
public final class KFunctionImpl$b {
    /** LL6/o; */
    public Object e;

    /** <init>(LL6/o;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.L6.KFunctionImpl$b) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()LM6/e; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i10 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.L6.RuntimeTypeMapper$K.a;
                    o1 = ((api.L6.KFunctionImpl$b) self).e;
                    o1 = ((api.L6.KFunctionImpl) o1).T();
                    o0 = ((api.L6.RuntimeTypeMapper$K) o0).g(o1);
                    i1 = (o0 instanceof api.L6.RuntimeTypeMapper$e ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i1 == 0) { block = 7; continue; }
                case 1:
                    o1 = ((api.L6.KFunctionImpl$b) self).e;
                    o1 = ((api.L6.KFunctionImpl) o1).T();
                    o4 = ((api.R6.FunctionDescriptor) o1).b();
                    o5 = "getContainingDeclaration(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o5);
                    i4 = api.u7.h.d(o4);
                    if (i4 == 0) { block = 6; continue; }
                case 2:
                    i4 = (o1 instanceof api.R6.ConstructorDescriptor ? 1 : 0);
                    if (i4 == 0) { block = 6; continue; }
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.R6.ConstructorDescriptor.class);
                    i1 = ((api.R6.ConstructorDescriptor) o1).x();
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = api.L6.KotlinReflectionInternalError.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ((api.L6.KFunctionImpl$b) self).e;
                    o2 = ((api.L6.KFunctionImpl) o2).T();
                    o2 = ((api.R6.FunctionDescriptor) o2).b();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = " cannot have default arguments";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.L6.KotlinReflectionInternalError) o0).$init(o1);
                    throw (Throwable) o0;
                case 6:
                    o1 = ((api.L6.KFunctionImpl$b) self).e;
                    o1 = ((api.L6.KFunctionImpl) o1).getContainer();
                    o0 = bridge.Runtime.cast(o0, api.L6.RuntimeTypeMapper$e.class);
                    o4 = ((api.L6.RuntimeTypeMapper$e) o0).c();
                    o0 = ((api.L6.RuntimeTypeMapper$e) o0).b();
                    o5 = ((api.L6.KFunctionImpl$b) self).e;
                    o5 = ((api.L6.KFunctionImpl) o5).getCaller();
                    o5 = ((api.M6.Caller$e) o5).getMember();
                    api.kotlin.jvm.internal.Intrinsics.c(o5);
                    i5 = ((api.java.lang.reflect.Member) o5).getModifiers();
                    i5 = api.java.lang.reflect.Modifier.isStatic(i5);
                    i5 = i5 ^ i3;
                    o0 = ((api.L6.KDeclarationContainerImpl) o1).y(o4, o0, i5);
                    block = 20; continue;
                case 7:
                    i1 = (o0 instanceof api.L6.RuntimeTypeMapper$d$h$d ? 1 : 0);
                    i4 = 10;
                    if (i1 == 0) { block = 14; continue; }
                case 8:
                    o1 = ((api.L6.KFunctionImpl$b) self).e;
                    i1 = ((api.L6.KCallableImpl) o1).isAnnotationConstructor();
                    if (i1 == 0) { block = 13; continue; }
                case 9:
                    o0 = ((api.L6.KFunctionImpl$b) self).e;
                    o0 = ((api.L6.KFunctionImpl) o0).getContainer();
                    o6 = ((api.kotlin.jvm.internal.ClassBasedDeclarationContainer) o0).i();
                    o0 = ((api.L6.KFunctionImpl$b) self).e;
                    o0 = ((api.L6.KCallableImpl) o0).getParameters();
                    o7 = api.java.util.ArrayList.$allocate();
                    i1 = api.n6.q.x(o0, i4);
                    ((api.java.util.ArrayList) o7).$init(i1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 10:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.I6.KParameter.class);
                    o1 = ((api.I6.KParameter) o1).getName();
                    api.kotlin.jvm.internal.Intrinsics.c(o1);
                    ((api.java.util.Collection) o7).add(o1);
                    block = 10; continue;
                case 12:
                    o8 = api.M6.AnnotationConstructorCaller$a$a$a.CALL_BY_NAME;
                    o9 = api.M6.AnnotationConstructorCaller$b$a$b.KOTLIN;
                    o0 = api.M6.AnnotationConstructorCaller$a.$allocate();
                    i10 = 0;
                    o10 = null;
                    i11 = 16;
                    i12 = 0;
                    o12 = null;
                    o5 = o0;
                    ((api.M6.AnnotationConstructorCaller$a) o5).$init(o6, o7, o8, o9, o10, i11, o12);
                    return o0;
                case 13:
                    o1 = ((api.L6.KFunctionImpl$b) self).e;
                    o1 = ((api.L6.KFunctionImpl) o1).getContainer();
                    o0 = bridge.Runtime.cast(o0, api.L6.RuntimeTypeMapper$d$h$d.class);
                    o0 = ((api.L6.RuntimeTypeMapper$d$h$d) o0).b();
                    o0 = ((api.L6.KDeclarationContainerImpl) o1).x(o0);
                    block = 20; continue;
                case 14:
                    i1 = (o0 instanceof api.L6.RuntimeTypeMapper$a$h$a ? 1 : 0);
                    if (i1 == 0) { block = 19; continue; }
                case 15:
                    o0 = bridge.Runtime.cast(o0, api.L6.RuntimeTypeMapper$a$h$a.class);
                    o10 = ((api.L6.RuntimeTypeMapper$a$h$a) o0).b();
                    o0 = ((api.L6.KFunctionImpl$b) self).e;
                    o0 = ((api.L6.KFunctionImpl) o0).getContainer();
                    o6 = ((api.kotlin.jvm.internal.ClassBasedDeclarationContainer) o0).i();
                    o7 = api.java.util.ArrayList.$allocate();
                    i0 = api.n6.q.x(o10, i4);
                    ((api.java.util.ArrayList) o7).$init(i0);
                    o0 = ((api.java.lang.Iterable) o10).iterator();
                case 16:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.reflect.Method.class);
                    o1 = ((api.java.lang.reflect.Method) o1).getName();
                    ((api.java.util.Collection) o7).add(o1);
                    block = 16; continue;
                case 18:
                    o8 = api.M6.AnnotationConstructorCaller$a$a$a.CALL_BY_NAME;
                    o9 = api.M6.AnnotationConstructorCaller$b$a$b.JAVA;
                    o0 = api.M6.AnnotationConstructorCaller$a.$allocate();
                    o5 = o0;
                    ((api.M6.AnnotationConstructorCaller$a) o5).$init(o6, o7, o8, o9, o10);
                    return o0;
                case 19:
                    o0 = o2;
                case 20:
                    i1 = (o0 instanceof api.java.lang.reflect.Constructor ? 1 : 0);
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    o1 = ((api.L6.KFunctionImpl$b) self).e;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Constructor.class);
                    o4 = ((api.L6.KFunctionImpl) o1).T();
                    o0 = api.L6.KFunctionImpl.J(o1, o0, o4, i3);
                    block = 28; continue;
                case 22:
                    i1 = (o0 instanceof api.java.lang.reflect.Method ? 1 : 0);
                    if (i1 == 0) { block = 27; continue; }
                case 23:
                    o1 = ((api.L6.KFunctionImpl$b) self).e;
                    o1 = ((api.L6.KFunctionImpl) o1).T();
                    o1 = ((api.S6.Annotations$a) o1).getAnnotations();
                    o4 = api.L6.N.l();
                    o1 = ((api.S6.Annotations$g) o1).f(o4);
                    if (o1 == null) { block = 26; continue; }
                case 24:
                    o1 = ((api.L6.KFunctionImpl$b) self).e;
                    o1 = ((api.L6.KFunctionImpl) o1).T();
                    o1 = ((api.R6.FunctionDescriptor) o1).b();
                    o4 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.d(o1, o4);
                    o1 = bridge.Runtime.cast(o1, api.R6.ClassDescriptor.class);
                    i1 = ((api.R6.ClassDescriptor) o1).v();
                    if (i1 != 0) { block = 26; continue; }
                case 25:
                    o1 = ((api.L6.KFunctionImpl$b) self).e;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Method.class);
                    o0 = api.L6.KFunctionImpl.L(o1, o0);
                    block = 28; continue;
                case 26:
                    o1 = ((api.L6.KFunctionImpl$b) self).e;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Method.class);
                    o0 = api.L6.KFunctionImpl.M(o1, o0);
                    block = 28; continue;
                case 27:
                    o0 = o2;
                case 28:
                    if (o0 == null) { block = 30; continue; }
                case 29:
                    o1 = ((api.L6.KFunctionImpl$b) self).e;
                    o1 = ((api.L6.KFunctionImpl) o1).T();
                    o2 = api.M6.ValueClassAwareCaller$k.h(o0, o1, i3);
                case 30:
                    return o2;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KFunctionImpl$b) self).a();
        return o0;
    }
}

package lowered.L6;

/** KFunctionImpl.kt (L6.o$a) */
public final class KFunctionImpl$a {
    /** LL6/o; */
    public Object e;

    /** <init>(LL6/o;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.L6.KFunctionImpl$a) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()LM6/e; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.L6.RuntimeTypeMapper$K.a;
                    o1 = ((api.L6.KFunctionImpl$a) self).e;
                    o1 = ((api.L6.KFunctionImpl) o1).T();
                    o0 = ((api.L6.RuntimeTypeMapper$K) o0).g(o1);
                    i1 = (o0 instanceof api.L6.RuntimeTypeMapper$d$h$d ? 1 : 0);
                    i2 = 10;
                    if (i1 == 0) { block = 7; continue; }
                case 1:
                    o1 = ((api.L6.KFunctionImpl$a) self).e;
                    i1 = ((api.L6.KCallableImpl) o1).isAnnotationConstructor();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.L6.KFunctionImpl$a) self).e;
                    o0 = ((api.L6.KFunctionImpl) o0).getContainer();
                    o4 = ((api.kotlin.jvm.internal.ClassBasedDeclarationContainer) o0).i();
                    o0 = ((api.L6.KFunctionImpl$a) self).e;
                    o0 = ((api.L6.KCallableImpl) o0).getParameters();
                    o5 = api.java.util.ArrayList.$allocate();
                    i1 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o5).$init(i1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.I6.KParameter.class);
                    o1 = ((api.I6.KParameter) o1).getName();
                    api.kotlin.jvm.internal.Intrinsics.c(o1);
                    ((api.java.util.Collection) o5).add(o1);
                    block = 3; continue;
                case 5:
                    o6 = api.M6.AnnotationConstructorCaller$a$a$a.POSITIONAL_CALL;
                    o7 = api.M6.AnnotationConstructorCaller$b$a$b.KOTLIN;
                    o0 = api.M6.AnnotationConstructorCaller$a.$allocate();
                    i8 = 0;
                    o8 = null;
                    i9 = 16;
                    i10 = 0;
                    o10 = null;
                    o3 = o0;
                    ((api.M6.AnnotationConstructorCaller$a) o3).$init(o4, o5, o6, o7, o8, i9, o10);
                    return o0;
                case 6:
                    o1 = ((api.L6.KFunctionImpl$a) self).e;
                    o1 = ((api.L6.KFunctionImpl) o1).getContainer();
                    o0 = bridge.Runtime.cast(o0, api.L6.RuntimeTypeMapper$d$h$d.class);
                    o0 = ((api.L6.RuntimeTypeMapper$d$h$d) o0).b();
                    o0 = ((api.L6.KDeclarationContainerImpl) o1).w(o0);
                    block = 17; continue;
                case 7:
                    i1 = (o0 instanceof api.L6.RuntimeTypeMapper$e ? 1 : 0);
                    if (i1 == 0) { block = 13; continue; }
                case 8:
                    o1 = ((api.L6.KFunctionImpl$a) self).e;
                    o1 = ((api.L6.KFunctionImpl) o1).T();
                    o2 = ((api.R6.FunctionDescriptor) o1).b();
                    o3 = "getContainingDeclaration(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    i2 = api.u7.h.d(o2);
                    if (i2 == 0) { block = 12; continue; }
                case 9:
                    i2 = (o1 instanceof api.R6.ConstructorDescriptor ? 1 : 0);
                    if (i2 == 0) { block = 12; continue; }
                case 10:
                    o1 = bridge.Runtime.cast(o1, api.R6.ConstructorDescriptor.class);
                    i1 = ((api.R6.ConstructorDescriptor) o1).x();
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o1 = api.M6.ValueClassAwareCaller$b.$allocate();
                    o2 = ((api.L6.KFunctionImpl$a) self).e;
                    o2 = ((api.L6.KFunctionImpl) o2).T();
                    o3 = ((api.L6.KFunctionImpl$a) self).e;
                    o3 = ((api.L6.KFunctionImpl) o3).getContainer();
                    o0 = bridge.Runtime.cast(o0, api.L6.RuntimeTypeMapper$e.class);
                    o0 = ((api.L6.RuntimeTypeMapper$e) o0).b();
                    o4 = ((api.L6.KFunctionImpl$a) self).e;
                    o4 = ((api.L6.KFunctionImpl) o4).T();
                    o4 = ((api.R6.CallableDescriptor) o4).i();
                    o5 = "getValueParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o5);
                    ((api.M6.ValueClassAwareCaller$b) o1).$init(o2, o3, o0, o4);
                    return o1;
                case 12:
                    o1 = ((api.L6.KFunctionImpl$a) self).e;
                    o1 = ((api.L6.KFunctionImpl) o1).getContainer();
                    o0 = bridge.Runtime.cast(o0, api.L6.RuntimeTypeMapper$e.class);
                    o2 = ((api.L6.RuntimeTypeMapper$e) o0).c();
                    o0 = ((api.L6.RuntimeTypeMapper$e) o0).b();
                    o0 = ((api.L6.KDeclarationContainerImpl) o1).A(o2, o0);
                    block = 17; continue;
                case 13:
                    i1 = (o0 instanceof api.L6.RuntimeTypeMapper$c$h$c ? 1 : 0);
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    o0 = bridge.Runtime.cast(o0, api.L6.RuntimeTypeMapper$c$h$c.class);
                    o0 = ((api.L6.RuntimeTypeMapper$c$h$c) o0).b();
                    block = 17; continue;
                case 15:
                    i1 = (o0 instanceof api.L6.RuntimeTypeMapper$b$h$b ? 1 : 0);
                    if (i1 == 0) { block = 27; continue; }
                case 16:
                    o0 = bridge.Runtime.cast(o0, api.L6.RuntimeTypeMapper$b$h$b.class);
                    o0 = ((api.L6.RuntimeTypeMapper$b$h$b) o0).b();
                case 17:
                    i1 = (o0 instanceof api.java.lang.reflect.Constructor ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 19; continue; }
                case 18:
                    o1 = ((api.L6.KFunctionImpl$a) self).e;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Constructor.class);
                    o3 = ((api.L6.KFunctionImpl) o1).T();
                    o0 = api.L6.KFunctionImpl.J(o1, o0, o3, i2);
                    block = 25; continue;
                case 19:
                    i1 = (o0 instanceof api.java.lang.reflect.Method ? 1 : 0);
                    if (i1 == 0) { block = 26; continue; }
                case 20:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Method.class);
                    i1 = ((api.java.lang.reflect.Method) o0).getModifiers();
                    i1 = api.java.lang.reflect.Modifier.isStatic(i1);
                    if (i1 != 0) { block = 22; continue; }
                case 21:
                    o1 = ((api.L6.KFunctionImpl$a) self).e;
                    o0 = api.L6.KFunctionImpl.K(o1, o0);
                    block = 25; continue;
                case 22:
                    o1 = ((api.L6.KFunctionImpl$a) self).e;
                    o1 = ((api.L6.KFunctionImpl) o1).T();
                    o1 = ((api.S6.Annotations$a) o1).getAnnotations();
                    o3 = api.L6.N.l();
                    o1 = ((api.S6.Annotations$g) o1).f(o3);
                    if (o1 == null) { block = 24; continue; }
                case 23:
                    o1 = ((api.L6.KFunctionImpl$a) self).e;
                    o0 = api.L6.KFunctionImpl.L(o1, o0);
                    block = 25; continue;
                case 24:
                    o1 = ((api.L6.KFunctionImpl$a) self).e;
                    o0 = api.L6.KFunctionImpl.M(o1, o0);
                case 25:
                    o1 = ((api.L6.KFunctionImpl$a) self).e;
                    o1 = ((api.L6.KFunctionImpl) o1).T();
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    o0 = api.M6.ValueClassAwareCaller$k.i(o0, o1, i2, i3, o4);
                    return o0;
                case 26:
                    o1 = api.L6.KotlinReflectionInternalError.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Could not compute caller for function: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.L6.KFunctionImpl$a) self).e;
                    o3 = ((api.L6.KFunctionImpl) o3).T();
                    ((api.java.lang.StringBuilder) o2).append$2(o3);
                    o3 = " (member = ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    i0 = 41;
                    ((api.java.lang.StringBuilder) o2).append$2(i0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.L6.KotlinReflectionInternalError) o1).$init(o0);
                    throw (Throwable) o1;
                case 27:
                    i1 = (o0 instanceof api.L6.RuntimeTypeMapper$a$h$a ? 1 : 0);
                    if (i1 == 0) { block = 32; continue; }
                case 28:
                    o0 = bridge.Runtime.cast(o0, api.L6.RuntimeTypeMapper$a$h$a.class);
                    o8 = ((api.L6.RuntimeTypeMapper$a$h$a) o0).b();
                    o0 = ((api.L6.KFunctionImpl$a) self).e;
                    o0 = ((api.L6.KFunctionImpl) o0).getContainer();
                    o4 = ((api.kotlin.jvm.internal.ClassBasedDeclarationContainer) o0).i();
                    o5 = api.java.util.ArrayList.$allocate();
                    i0 = api.n6.q.x(o8, i2);
                    ((api.java.util.ArrayList) o5).$init(i0);
                    o0 = ((api.java.lang.Iterable) o8).iterator();
                case 29:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 31; continue; }
                case 30:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.reflect.Method.class);
                    o1 = ((api.java.lang.reflect.Method) o1).getName();
                    ((api.java.util.Collection) o5).add(o1);
                    block = 29; continue;
                case 31:
                    o6 = api.M6.AnnotationConstructorCaller$a$a$a.POSITIONAL_CALL;
                    o7 = api.M6.AnnotationConstructorCaller$b$a$b.JAVA;
                    o0 = api.M6.AnnotationConstructorCaller$a.$allocate();
                    o3 = o0;
                    ((api.M6.AnnotationConstructorCaller$a) o3).$init(o4, o5, o6, o7, o8);
                    return o0;
                case 32:
                    o0 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KFunctionImpl$a) self).a();
        return o0;
    }
}

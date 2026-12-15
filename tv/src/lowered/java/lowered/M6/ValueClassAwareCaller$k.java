package lowered.M6;

/** ValueClassAwareCaller.kt (M6.k) */
public final class ValueClassAwareCaller$k {

    /** a(LM6/e;ILR6/b;Z)V */
    public static void a(Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        api.M6.ValueClassAwareCaller$k.f(arg1, arg2, arg3, arg4);
        return;
    }

    /** b(Ljava/lang/Class;LR6/b;)Ljava/lang/reflect/Method; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        arg1 = api.M6.ValueClassAwareCaller$k.j(arg1, arg2);
        return arg1;
    }

    /** c(LI7/O;LR6/b;)Ljava/util/List; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        arg1 = api.M6.ValueClassAwareCaller$k.o(arg1, arg2);
        return arg1;
    }

    /** d(LR6/b;Lkotlin/jvm/functions/Function1;)Ljava/util/List; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        arg1 = api.M6.ValueClassAwareCaller$k.q(arg1, arg2);
        return arg1;
    }

    /** e(LI7/G;)Ljava/lang/Class; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = api.M6.ValueClassAwareCaller$k.r(arg1);
        return arg1;
    }

    /** f(LM6/e;ILR6/b;Z)V */
    public static void f(Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.M6.Caller$g.a(arg1);
                    if (i0 != arg2) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.L6.KotlinReflectionInternalError.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Inconsistent number of parameters in the descriptor and Java reflection object: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = api.M6.Caller$g.a(arg1);
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o2 = " != ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    oA1 = "\nCalling: ";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    ((api.java.lang.StringBuilder) o1).append$2(arg3);
                    oA1 = "\nParameter types: ";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    arg1 = ((api.M6.Caller$e) arg1).a();
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ")\nDefault: ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append$3(arg4);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.L6.KotlinReflectionInternalError) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** g(Ljava/lang/Object;LR6/b;)Ljava/lang/Object; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "descriptor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = (arg2 instanceof api.R6.PropertyDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.R6.VariableDescriptor.class);
                    i0 = api.u7.h.e(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return arg1;
                case 3:
                    o0 = api.M6.ValueClassAwareCaller$k.k(arg2);
                    if (o0 == null) { block = 8; continue; }
                case 4:
                    o0 = api.M6.ValueClassAwareCaller$k.r(o0);
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    arg2 = api.M6.ValueClassAwareCaller$k.l(o0, arg2);
                    if (arg2 != null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.java.lang.reflect.Method) arg2).invoke(arg1, o0);
                case 8:
                    return arg1;
            }
        }
    }

    /** h(LM6/e;LR6/b;Z)LM6/e; */
    public static Object h(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "descriptor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = api.u7.h.a(arg2);
                    if (i0 != 0) { block = 19; continue; }
                case 1:
                    o0 = ((api.R6.CallableDescriptor) arg2).m0();
                    o1 = "getContextReceiverParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    o2 = "getType(...)";
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.R6.ReceiverParameterDescriptor.class);
                    o1 = ((api.R6.ValueDescriptor) o1).getType();
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    i1 = api.u7.h.h(o1);
                    if (i1 == 0) { block = 5; continue; }
                case 7:
                    block = 19; continue;
                case 8:
                    o0 = ((api.R6.CallableDescriptor) arg2).i();
                    o1 = "getValueParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    if (i1 == 0) { block = 11; continue; }
                case 9:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    block = 15; continue;
                case 11:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 12:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 15; continue; }
                case 13:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.R6.ValueParameterDescriptor.class);
                    o1 = ((api.R6.ValueDescriptor) o1).getType();
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    i1 = api.u7.h.h(o1);
                    if (i1 == 0) { block = 12; continue; }
                case 14:
                    block = 19; continue;
                case 15:
                    o0 = ((api.R6.CallableDescriptor) arg2).getReturnType();
                    if (o0 == null) { block = 18; continue; }
                case 16:
                    i0 = api.u7.h.c(o0);
                    i1 = 1;
                    if (i0 != i1) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    i0 = api.M6.ValueClassAwareCaller$k.p(arg2);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    o0 = api.M6.ValueClassAwareCaller$j.$allocate();
                    ((api.M6.ValueClassAwareCaller$j) o0).$init(arg2, arg1, arg3);
                    arg1 = o0;
                case 20:
                    return arg1;
            }
        }
    }

    /** i(LM6/e;LR6/b;ZILjava/lang/Object;)LM6/e; */
    public static Object i(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA2 = null;
                case 2:
                    arg1 = api.M6.ValueClassAwareCaller$k.h(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** j(Ljava/lang/Class;LR6/b;)Ljava/lang/reflect/Method; */
    public static Object j(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "box-impl";
                        o1 = api.M6.ValueClassAwareCaller$k.l(arg1, arg2);
                        o1 = ((api.java.lang.reflect.Method) o1).getReturnType();
                        o1 = new api.java.lang.Class[] {(api.java.lang.Class) o1};
                        o0 = ((api.java.lang.Class) arg1).getDeclaredMethod(o0, o1);
                        api.kotlin.jvm.internal.Intrinsics.c(o0);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    o0 = api.L6.KotlinReflectionInternalError.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "No box method found in inline class: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = " (calling ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append$2(arg2);
                    iA0 = 41;
                    ((api.java.lang.StringBuilder) o1).append$2(iA0);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.L6.KotlinReflectionInternalError) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** k(LR6/b;)LI7/G; */
    public static Object k(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.R6.CallableDescriptor) arg1).h0();
                    o1 = ((api.R6.CallableDescriptor) arg1).b0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.R6.ValueDescriptor) o0).getType();
                    block = 11; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    arg1 = o0;
                    block = 11; continue;
                case 4:
                    i2 = (arg1 instanceof api.R6.ConstructorDescriptor ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.R6.ValueDescriptor) o1).getType();
                    block = 11; continue;
                case 6:
                    arg1 = ((api.R6.DeclarationDescriptorNonRoot) arg1).b();
                    i1 = (arg1 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ClassDescriptor.class);
                    block = 9; continue;
                case 8:
                    arg1 = o0;
                case 9:
                    if (arg1 == null) { block = 3; continue; }
                case 10:
                    arg1 = ((api.R6.ClassDescriptor) arg1).r();
                case 11:
                    return arg1;
            }
        }
    }

    /** l(Ljava/lang/Class;LR6/b;)Ljava/lang/reflect/Method; */
    public static Object l(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "descriptor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                case 1:
                    try {
                        o0 = "unbox-impl";
                        i1 = 0;
                        o1 = null;
                        o0 = ((api.java.lang.Class) arg1).getDeclaredMethod(o0, o1);
                        api.kotlin.jvm.internal.Intrinsics.c(o0);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o0;
                case 3:
                    o0 = api.L6.KotlinReflectionInternalError.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "No unbox method found in inline class: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = " (calling ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append$2(arg2);
                    iA0 = 41;
                    ((api.java.lang.StringBuilder) o1).append$2(iA0);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.L6.KotlinReflectionInternalError) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** m(LI7/O;)Ljava/util/List; */
    public static Object m(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.I7.TypeSubstitution$p0.a(arg1);
                    o0 = api.M6.ValueClassAwareCaller$k.n(o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 8; continue; }
                case 1:
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i4 = api.n6.q.x(o0, i3);
                    ((api.java.util.ArrayList) o2).$init(i4);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "unbox-impl-";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.java.util.Collection) o2).add(o4);
                    block = 2; continue;
                case 4:
                    arg1 = ((api.I7.KotlinType$G) arg1).J0();
                    arg1 = ((api.I7.TypeConstructor) arg1).q();
                    o0 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.d(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ClassDescriptor.class);
                    arg1 = api.L6.N.s(arg1);
                    api.kotlin.jvm.internal.Intrinsics.c(arg1);
                    o0 = api.java.util.ArrayList.$allocate();
                    i3 = api.n6.q.x(o2, i3);
                    ((api.java.util.ArrayList) o0).$init(i3);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o3 = ((api.java.lang.Class) arg1).getDeclaredMethod(o3, o1);
                    ((api.java.util.Collection) o0).add(o3);
                    block = 5; continue;
                case 7:
                    return o0;
                case 8:
                    return o1;
            }
        }
    }

    /** n(LI7/O;)Ljava/util/List; */
    public static Object n(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.u7.h.i(arg1);
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    arg1 = ((api.I7.KotlinType$G) arg1).J0();
                    arg1 = ((api.I7.TypeConstructor) arg1).q();
                    o0 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.d(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ClassDescriptor.class);
                    arg1 = api.y7.DescriptorUtils.q(arg1);
                    api.kotlin.jvm.internal.Intrinsics.c(arg1);
                    arg1 = ((api.R6.MultiFieldValueClassRepresentation) arg1).b();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.m6.Tuples$n.class);
                    o2 = ((api.m6.Tuples$n) o1).a();
                    o2 = bridge.Runtime.cast(o2, api.q7.Name.class);
                    o1 = ((api.m6.Tuples$n) o1).b();
                    o1 = bridge.Runtime.cast(o1, api.I7.KotlinType$O.class);
                    o1 = api.M6.ValueClassAwareCaller$k.n(o1);
                    if (o1 == null) { block = 7; continue; }
                case 4:
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.n6.q.x(o1, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 8; continue; }
                case 6:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = ((api.q7.Name) o2).g();
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    i6 = 45;
                    ((api.java.lang.StringBuilder) o5).append$2(i6);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.java.util.Collection) o3).add(o4);
                    block = 5; continue;
                case 7:
                    o1 = ((api.q7.Name) o2).g();
                    o3 = api.n6.q.e(o1);
                case 8:
                    api.n6.q.C(o0, o3);
                    block = 2; continue;
                case 9:
                    i0 = 0;
                    o0 = null;
                case 10:
                    return o0;
            }
        }
    }

    /** o(LI7/O;LR6/b;)Ljava/util/List; */
    public static Object o(Object type, Object descriptor) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.M6.ValueClassAwareCaller$k.m(type);
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    type = api.M6.ValueClassAwareCaller$k.r(type);
                    if (type == null) { block = 4; continue; }
                case 2:
                    type = api.M6.ValueClassAwareCaller$k.l(type, descriptor);
                    if (type == null) { block = 4; continue; }
                case 3:
                    o0 = api.n6.q.e(type);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return o0;
            }
        }
    }

    /** p(LR6/b;)Z */
    public static int p(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.M6.ValueClassAwareCaller$k.k(arg1);
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    iA0 = api.u7.h.h(arg1);
                    i1 = 1;
                    if (iA0 != i1) { block = 3; continue; }
                case 2:
                    i0 = i1;
                case 3:
                    return i0;
            }
        }
    }

    /** q(LR6/b;Lkotlin/jvm/functions/Function1;)Ljava/util/List; */
    public static Object q(Object descriptor, Object isSpecificClass) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.R6.CallableDescriptor) descriptor).h0();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.R6.ValueDescriptor) o1).getType();
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    ((api.java.util.ArrayList) o0).add(o1);
                    block = 11; continue;
                case 5:
                    i1 = (descriptor instanceof api.R6.ConstructorDescriptor ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    isSpecificClass = descriptor;
                    isSpecificClass = bridge.Runtime.cast(isSpecificClass, api.R6.ConstructorDescriptor.class);
                    isSpecificClass = ((api.R6.ConstructorDescriptor) isSpecificClass).y();
                    o1 = "getConstructedClass(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(isSpecificClass, o1);
                    i1 = ((api.R6.ClassifierDescriptorWithTypeParameters) isSpecificClass).J();
                    if (i1 == 0) { block = 11; continue; }
                case 7:
                    isSpecificClass = ((api.R6.ClassDescriptor) isSpecificClass).b();
                    o1 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.d(isSpecificClass, o1);
                    isSpecificClass = bridge.Runtime.cast(isSpecificClass, api.R6.ClassDescriptor.class);
                    isSpecificClass = ((api.R6.ClassDescriptor) isSpecificClass).r();
                    ((api.java.util.ArrayList) o0).add(isSpecificClass);
                    block = 11; continue;
                case 8:
                    o1 = ((api.R6.DeclarationDescriptorNonRoot) descriptor).b();
                    o2 = "getContainingDeclaration(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    i2 = (o1 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (i2 == 0) { block = 11; continue; }
                case 9:
                    isSpecificClass = ((api.kotlin.jvm.functions.Function1) isSpecificClass).invoke(o1);
                    isSpecificClass = bridge.Runtime.cast(isSpecificClass, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) isSpecificClass).booleanValue();
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    o1 = bridge.Runtime.cast(o1, api.R6.ClassDescriptor.class);
                    isSpecificClass = ((api.R6.ClassDescriptor) o1).r();
                    ((api.java.util.ArrayList) o0).add(isSpecificClass);
                case 11:
                    descriptor = ((api.R6.CallableDescriptor) descriptor).i();
                    isSpecificClass = "getValueParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(descriptor, isSpecificClass);
                    descriptor = ((api.java.lang.Iterable) descriptor).iterator();
                case 12:
                    iA1 = ((api.java.util.Iterator) descriptor).hasNext();
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    isSpecificClass = ((api.java.util.Iterator) descriptor).next();
                    isSpecificClass = bridge.Runtime.cast(isSpecificClass, api.R6.ValueParameterDescriptor.class);
                    isSpecificClass = ((api.R6.ValueDescriptor) isSpecificClass).getType();
                    ((api.java.util.Collection) o0).add(isSpecificClass);
                    block = 12; continue;
                case 14:
                    return o0;
            }
        }
    }

    /** r(LI7/G;)Ljava/lang/Class; */
    public static Object r(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I7.KotlinType$G) arg1).J0();
                    o0 = ((api.I7.TypeConstructor) o0).q();
                    o0 = api.M6.ValueClassAwareCaller$k.s(o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i2 = api.I7.TypeUtils.l(arg1);
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    arg1 = api.u7.h.k(arg1);
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    i2 = api.I7.TypeUtils.l(arg1);
                    if (i2 != 0) { block = 9; continue; }
                case 7:
                    iA0 = api.O6.KotlinBuiltIns.s0(arg1);
                    if (iA0 != 0) { block = 9; continue; }
                case 8:
                    return o0;
                case 9:
                    return o1;
            }
        }
    }

    /** s(LR6/m;)Ljava/lang/Class; */
    public static Object s(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    i0 = api.u7.h.b(arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.R6.ClassDescriptor.class);
                    o1 = api.L6.N.s(o0);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    o1 = api.L6.KotlinReflectionInternalError.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Class object for the class ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o0 = ((api.R6.Named) o0).getName();
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = " cannot be found (classId=";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ClassifierDescriptor.class);
                    arg1 = api.y7.DescriptorUtils.k(arg1);
                    ((api.java.lang.StringBuilder) o2).append$2(arg1);
                    iA0 = 41;
                    ((api.java.lang.StringBuilder) o2).append$2(iA0);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.L6.KotlinReflectionInternalError) o1).$init(arg1);
                    throw (Throwable) o1;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    return o1;
            }
        }
    }

    /** t(LR6/h;)Ljava/lang/String; */
    public static Object t(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = api.y7.DescriptorUtils.k(arg1);
        api.kotlin.jvm.internal.Intrinsics.c(arg1);
        arg1 = ((api.q7.ClassId) arg1).c();
        o0 = "asString(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
        arg1 = api.p7.ClassMapperLite.b(arg1);
        return arg1;
    }
}

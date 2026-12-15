package lowered.L6;

/** KFunctionImpl.kt (L6.o) */
public final class KFunctionImpl {
    /** [LI6/k; */
    public static Object[] t;
    /** LL6/n; */
    public Object container;
    public String signature;
    /** Ljava/lang/Object; */
    public Object rawBoundReceiver;
    /** LL6/H$a; */
    public Object descriptor;
    /** Lm6/g; */
    public Object caller;
    /** Lm6/g; */
    public Object defaultCaller;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.L6.KFunctionImpl.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o2 = "descriptor";
        o3 = "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o0).$init(o1, o2, o3);
        o0 = api.kotlin.jvm.internal.Reflection.h(o0);
        i1 = 1;
        o1 = new api.I6.KProperty$k[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        api.L6.KFunctionImpl.t = o1;
        return;
    }

    /** <init>(LL6/n;LR6/y;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i6 = 0, i7 = 0, i8 = 0;
        o0 = "container";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "descriptor";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = ((api.R6.Named) arg2).getName();
        o3 = ((api.q7.Name) o0).e();
        o0 = "asString(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o3, o0);
        o0 = api.L6.RuntimeTypeMapper$K.a;
        o0 = ((api.L6.RuntimeTypeMapper$K) o0).g(arg2);
        o4 = ((api.L6.RuntimeTypeMapper$h) o0).a();
        i7 = 16;
        i8 = 0;
        o8 = null;
        i6 = 0;
        o6 = null;
        o1 = self;
        o2 = arg1;
        o5 = arg2;
        ((api.L6.KFunctionImpl) o1).$init(o2, o3, o4, o5, o6, i7, o8);
        return;
    }

    /** <init>(LL6/n;Ljava/lang/String;Ljava/lang/String;LR6/y;Ljava/lang/Object;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.L6.KCallableImpl) self).$init();
        ((api.L6.KFunctionImpl) self).container = arg1;
        ((api.L6.KFunctionImpl) self).signature = arg3;
        ((api.L6.KFunctionImpl) self).rawBoundReceiver = arg5;
        arg1 = api.L6.KFunctionImpl$c.$allocate();
        ((api.L6.KFunctionImpl$c) arg1).$init(self, arg2);
        arg1 = api.L6.ReflectProperties.c(arg4, arg1);
        ((api.L6.KFunctionImpl) self).descriptor = arg1;
        arg1 = api.m6.Lazy$k.PUBLICATION;
        arg2 = api.L6.KFunctionImpl$a.$allocate();
        ((api.L6.KFunctionImpl$a) arg2).$init(self);
        arg2 = api.m6.h.b(arg1, arg2);
        ((api.L6.KFunctionImpl) self).caller = arg2;
        arg2 = api.L6.KFunctionImpl$b.$allocate();
        ((api.L6.KFunctionImpl$b) arg2).$init(self);
        arg1 = api.m6.h.b(arg1, arg2);
        ((api.L6.KFunctionImpl) self).defaultCaller = arg1;
        return;
    }

    /** <init>(LL6/n;Ljava/lang/String;Ljava/lang/String;LR6/y;Ljava/lang/Object;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg6 = arg6 & 16;
                    if (arg6 == 0) { block = 2; continue; }
                case 1:
                    arg5 = api.kotlin.jvm.internal.CallableReference.NO_RECEIVER;
                case 2:
                    o5 = arg5;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    ((api.L6.KFunctionImpl) o0).$init(o1, o2, o3, o4, o5);
                    return;
            }
        }
    }

    /** <init>(LL6/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V */
    public static void initialize$4(Object self, Object container, Object name, Object signature, Object boundReceiver) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i5 = 0;
        o0 = "container";
        api.kotlin.jvm.internal.Intrinsics.f(container, o0);
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(name, o0);
        o0 = "signature";
        api.kotlin.jvm.internal.Intrinsics.f(signature, o0);
        i5 = 0;
        o5 = null;
        o1 = self;
        o2 = container;
        o3 = name;
        o4 = signature;
        o6 = boundReceiver;
        ((api.L6.KFunctionImpl) o1).$init(o2, o3, o4, o5, o6);
        return;
    }

    /** J(LL6/o;Ljava/lang/reflect/Constructor;LR6/y;Z)LM6/f; */
    public static Object J(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        arg1 = ((api.L6.KFunctionImpl) arg1).O(arg2, arg3, arg4);
        return arg1;
    }

    /** K(LL6/o;Ljava/lang/reflect/Method;)LM6/f$h; */
    public static Object K(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.L6.KFunctionImpl) arg1).P(arg2);
        return arg1;
    }

    /** L(LL6/o;Ljava/lang/reflect/Method;)LM6/f$h; */
    public static Object L(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.L6.KFunctionImpl) arg1).Q(arg2);
        return arg1;
    }

    /** M(LL6/o;Ljava/lang/reflect/Method;)LM6/f$h; */
    public static Object M(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.L6.KFunctionImpl) arg1).R(arg2);
        return arg1;
    }

    /** N(LL6/o;)Ljava/lang/String; */
    public static Object N(Object arg1) throws Throwable {
        arg1 = ((api.L6.KFunctionImpl) arg1).signature;
        return arg1;
    }

    /** S()Ljava/lang/Object; */
    public static Object getBoundReceiver(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L6.KFunctionImpl) self).rawBoundReceiver;
        o1 = ((api.L6.KFunctionImpl) self).T();
        o0 = api.M6.ValueClassAwareCaller$k.g(o0, o1);
        return o0;
    }

    /** C()LM6/e; */
    public static Object getCaller(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KFunctionImpl) self).caller;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.M6.Caller$e.class);
        return o0;
    }

    /** D()LL6/n; */
    public static Object getContainer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KFunctionImpl) self).container;
        return o0;
    }

    /** E()LM6/e; */
    public static Object getDefaultCaller(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KFunctionImpl) self).defaultCaller;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.M6.Caller$e.class);
        return o0;
    }

    /** F()LR6/b; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KFunctionImpl) self).T();
        return o0;
    }

    /** I()Z */
    public static int isBound(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.L6.KFunctionImpl) self).rawBoundReceiver;
        o1 = api.kotlin.jvm.internal.CallableReference.NO_RECEIVER;
        i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
        i0 = i0 ^ 1;
        return i0;
    }

    /** O(Ljava/lang/reflect/Constructor;LR6/y;Z)LM6/f; */
    public static Object O(Object self, Object member, Object descriptor, int isDefault) throws Throwable {
        Object oA3 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (isDefault != 0) { block = 5; continue; }
                case 1:
                    iA2 = api.z7.b.f(descriptor);
                    if (iA2 == 0) { block = 5; continue; }
                case 2:
                    iA2 = ((api.L6.KFunctionImpl) self).isBound();
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    descriptor = api.M6.CallerImpl$a.$allocate();
                    oA3 = ((api.L6.KFunctionImpl) self).getBoundReceiver();
                    ((api.M6.CallerImpl$a) descriptor).$init(member, oA3);
                    block = 8; continue;
                case 4:
                    descriptor = api.M6.CallerImpl$b.$allocate();
                    ((api.M6.CallerImpl$b) descriptor).$init(member);
                    block = 8; continue;
                case 5:
                    iA2 = ((api.L6.KFunctionImpl) self).isBound();
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    descriptor = api.M6.CallerImpl$c.$allocate();
                    oA3 = ((api.L6.KFunctionImpl) self).getBoundReceiver();
                    ((api.M6.CallerImpl$c) descriptor).$init(member, oA3);
                    block = 8; continue;
                case 7:
                    descriptor = api.M6.CallerImpl$e.$allocate();
                    ((api.M6.CallerImpl$e) descriptor).$init(member);
                case 8:
                    return descriptor;
            }
        }
    }

    /** P(Ljava/lang/reflect/Method;)LM6/f$h; */
    public static Object P(Object self, Object member) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.L6.KFunctionImpl) self).isBound();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.M6.CallerImpl$h$a.$allocate();
                    o1 = ((api.L6.KFunctionImpl) self).getBoundReceiver();
                    ((api.M6.CallerImpl$h$a) o0).$init(member, o1);
                    block = 3; continue;
                case 2:
                    o0 = api.M6.CallerImpl$h$e.$allocate();
                    ((api.M6.CallerImpl$h$e) o0).$init(member);
                case 3:
                    return o0;
            }
        }
    }

    /** Q(Ljava/lang/reflect/Method;)LM6/f$h; */
    public static Object Q(Object self, Object member) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.L6.KFunctionImpl) self).isBound();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.M6.CallerImpl$h$b.$allocate();
                    ((api.M6.CallerImpl$h$b) o0).$init(member);
                    block = 3; continue;
                case 2:
                    o0 = api.M6.CallerImpl$h$f.$allocate();
                    ((api.M6.CallerImpl$h$f) o0).$init(member);
                case 3:
                    return o0;
            }
        }
    }

    /** R(Ljava/lang/reflect/Method;)LM6/f$h; */
    public static Object R(Object self, Object member) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.L6.KFunctionImpl) self).isBound();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.M6.CallerImpl$h$c.$allocate();
                    o1 = ((api.L6.KFunctionImpl) self).getBoundReceiver();
                    ((api.M6.CallerImpl$h$c) o0).$init(member, o1);
                    block = 3; continue;
                case 2:
                    o0 = api.M6.CallerImpl$h$g.$allocate();
                    ((api.M6.CallerImpl$h$g) o0).$init(member);
                case 3:
                    return o0;
            }
        }
    }

    /** T()LR6/y; */
    public static Object T(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.L6.KFunctionImpl) self).descriptor;
        o1 = api.L6.KFunctionImpl.t;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.L6.ReflectProperties$b) o0).b(self, o1);
        o1 = "getValue(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.R6.FunctionDescriptor.class);
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    other = api.L6.N.c(other);
                    i0 = 0;
                    o0 = null;
                    if (other != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = ((api.L6.KFunctionImpl) self).getContainer();
                    o2 = ((api.L6.KFunctionImpl) other).getContainer();
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i1 == 0) { block = 7; continue; }
                case 3:
                    o1 = ((api.L6.KFunctionImpl) self).getName();
                    o2 = ((api.L6.KFunctionImpl) other).getName();
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.L6.KFunctionImpl) self).signature;
                    o2 = ((api.L6.KFunctionImpl) other).signature;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.L6.KFunctionImpl) self).rawBoundReceiver;
                    other = ((api.L6.KFunctionImpl) other).rawBoundReceiver;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o1, other);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    i0 = 1;
                case 7:
                    return i0;
            }
        }
    }

    /** getArity()I */
    public static int getArity(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.L6.KFunctionImpl) self).getCaller();
        i0 = api.M6.Caller$g.a(o0);
        return i0;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L6.KFunctionImpl) self).T();
        o0 = ((api.R6.Named) o0).getName();
        o0 = ((api.q7.Name) o0).e();
        o1 = "asString(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.L6.KFunctionImpl) self).getContainer();
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.L6.KFunctionImpl) self).getName();
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.L6.KFunctionImpl) self).signature;
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.L6.FunctionWithAllInvokes$a.a(self);
        return o0;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$2(Object self, Object arg1) throws Throwable {
        arg1 = api.L6.FunctionWithAllInvokes$a.b(self, arg1);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$3(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.L6.FunctionWithAllInvokes$a.c(self, arg1, arg2);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.L6.FunctionWithAllInvokes$a.d(self, arg1, arg2, arg3);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$5(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = api.L6.FunctionWithAllInvokes$a.e(self, arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$6(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        arg1 = api.L6.FunctionWithAllInvokes$a.f(self, arg1, arg2, arg3, arg4, arg5, arg6);
        return arg1;
    }

    /** isExternal()Z */
    public static int isExternal(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.L6.KFunctionImpl) self).T();
        i0 = ((api.R6.MemberDescriptor) o0).isExternal();
        return i0;
    }

    /** isInfix()Z */
    public static int isInfix(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.L6.KFunctionImpl) self).T();
        i0 = ((api.R6.FunctionDescriptor) o0).isInfix();
        return i0;
    }

    /** isInline()Z */
    public static int isInline(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.L6.KFunctionImpl) self).T();
        i0 = ((api.R6.FunctionDescriptor) o0).isInline();
        return i0;
    }

    /** isOperator()Z */
    public static int isOperator(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.L6.KFunctionImpl) self).T();
        i0 = ((api.R6.FunctionDescriptor) o0).isOperator();
        return i0;
    }

    /** isSuspend()Z */
    public static int isSuspend(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.L6.KFunctionImpl) self).T();
        i0 = ((api.R6.FunctionDescriptor) o0).isSuspend();
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.L6.ReflectionObjectRenderer.a;
        o1 = ((api.L6.KFunctionImpl) self).T();
        o0 = ((api.L6.ReflectionObjectRenderer) o0).d(o1);
        return o0;
    }
}

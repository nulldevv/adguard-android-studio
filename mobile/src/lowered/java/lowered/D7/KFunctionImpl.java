package lowered.D7;

/** KFunctionImpl.kt (D7.o) */
public final class KFunctionImpl {
    /** [LA7/k; */
    public static Object[] t;
    /** LD7/n; */
    public Object container;
    public String signature;
    /** Ljava/lang/Object; */
    public Object rawBoundReceiver;
    /** LD7/H$a; */
    public Object descriptor;
    /** Le7/g; */
    public Object caller;
    /** Le7/g; */
    public Object defaultCaller;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.D7.KFunctionImpl.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o2 = "descriptor";
        o3 = "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o0).$init(o1, o2, o3);
        o0 = api.kotlin.jvm.internal.Reflection.h(o0);
        i1 = 1;
        o1 = new api.A7.KProperty$k[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        api.D7.KFunctionImpl.t = o1;
        return;
    }

    /** <init>(LD7/n;LJ7/y;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i6 = 0, i7 = 0, i8 = 0;
        o0 = "container";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "descriptor";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = ((api.J7.Named) arg2).getName();
        o3 = ((api.i8.Name) o0).d();
        o0 = "asString(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o3, o0);
        o0 = api.D7.RuntimeTypeMapper$K.a;
        o0 = ((api.D7.RuntimeTypeMapper$K) o0).g(arg2);
        o4 = ((api.D7.RuntimeTypeMapper$h) o0).a();
        i7 = 16;
        i8 = 0;
        o8 = null;
        i6 = 0;
        o6 = null;
        o1 = self;
        o2 = arg1;
        o5 = arg2;
        ((api.D7.KFunctionImpl) o1).$init(o2, o3, o4, o5, o6, i7, o8);
        return;
    }

    /** <init>(LD7/n;Ljava/lang/String;Ljava/lang/String;LJ7/y;Ljava/lang/Object;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.D7.KCallableImpl) self).$init();
        ((api.D7.KFunctionImpl) self).container = arg1;
        ((api.D7.KFunctionImpl) self).signature = arg3;
        ((api.D7.KFunctionImpl) self).rawBoundReceiver = arg5;
        arg1 = api.D7.KFunctionImpl$c.$allocate();
        ((api.D7.KFunctionImpl$c) arg1).$init(self, arg2);
        arg1 = api.D7.ReflectProperties.b(arg4, arg1);
        ((api.D7.KFunctionImpl) self).descriptor = arg1;
        arg1 = api.e7.Lazy$k.PUBLICATION;
        arg2 = api.D7.KFunctionImpl$a.$allocate();
        ((api.D7.KFunctionImpl$a) arg2).$init(self);
        arg2 = api.e7.h.a(arg1, arg2);
        ((api.D7.KFunctionImpl) self).caller = arg2;
        arg2 = api.D7.KFunctionImpl$b.$allocate();
        ((api.D7.KFunctionImpl$b) arg2).$init(self);
        arg1 = api.e7.h.a(arg1, arg2);
        ((api.D7.KFunctionImpl) self).defaultCaller = arg1;
        return;
    }

    /** <init>(LD7/n;Ljava/lang/String;Ljava/lang/String;LJ7/y;Ljava/lang/Object;ILkotlin/jvm/internal/h;)V */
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
                    ((api.D7.KFunctionImpl) o0).$init(o1, o2, o3, o4, o5);
                    return;
            }
        }
    }

    /** <init>(LD7/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V */
    public static void initialize$4(Object self, Object container, Object name, Object signature, Object boundReceiver) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i5 = 0;
        o0 = "container";
        api.kotlin.jvm.internal.Intrinsics.g(container, o0);
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = "signature";
        api.kotlin.jvm.internal.Intrinsics.g(signature, o0);
        i5 = 0;
        o5 = null;
        o1 = self;
        o2 = container;
        o3 = name;
        o4 = signature;
        o6 = boundReceiver;
        ((api.D7.KFunctionImpl) o1).$init(o2, o3, o4, o5, o6);
        return;
    }

    /** J(LD7/o;Ljava/lang/reflect/Constructor;LJ7/y;Z)LE7/f; */
    public static Object J(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        arg1 = ((api.D7.KFunctionImpl) arg1).O(arg2, arg3, arg4);
        return arg1;
    }

    /** K(LD7/o;Ljava/lang/reflect/Method;)LE7/f$h; */
    public static Object K(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.D7.KFunctionImpl) arg1).P(arg2);
        return arg1;
    }

    /** L(LD7/o;Ljava/lang/reflect/Method;)LE7/f$h; */
    public static Object L(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.D7.KFunctionImpl) arg1).Q(arg2);
        return arg1;
    }

    /** M(LD7/o;Ljava/lang/reflect/Method;)LE7/f$h; */
    public static Object M(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.D7.KFunctionImpl) arg1).R(arg2);
        return arg1;
    }

    /** N(LD7/o;)Ljava/lang/String; */
    public static Object N(Object arg1) throws Throwable {
        arg1 = ((api.D7.KFunctionImpl) arg1).signature;
        return arg1;
    }

    /** S()Ljava/lang/Object; */
    public static Object getBoundReceiver(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.D7.KFunctionImpl) self).rawBoundReceiver;
        o1 = ((api.D7.KFunctionImpl) self).T();
        o0 = api.E7.ValueClassAwareCaller$k.g(o0, o1);
        return o0;
    }

    /** C()LE7/e; */
    public static Object getCaller(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KFunctionImpl) self).caller;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.E7.Caller$e.class);
        return o0;
    }

    /** D()LD7/n; */
    public static Object getContainer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KFunctionImpl) self).container;
        return o0;
    }

    /** E()LE7/e; */
    public static Object getDefaultCaller(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KFunctionImpl) self).defaultCaller;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.E7.Caller$e.class);
        return o0;
    }

    /** F()LJ7/b; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KFunctionImpl) self).T();
        return o0;
    }

    /** I()Z */
    public static int isBound(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.D7.KFunctionImpl) self).rawBoundReceiver;
        o1 = api.kotlin.jvm.internal.CallableReference.NO_RECEIVER;
        i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
        i0 = i0 ^ 1;
        return i0;
    }

    /** O(Ljava/lang/reflect/Constructor;LJ7/y;Z)LE7/f; */
    public static Object O(Object self, Object member, Object descriptor, int isDefault) throws Throwable {
        Object oA3 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (isDefault != 0) { block = 5; continue; }
                case 1:
                    iA2 = api.r8.b.f(descriptor);
                    if (iA2 == 0) { block = 5; continue; }
                case 2:
                    iA2 = ((api.D7.KFunctionImpl) self).isBound();
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    descriptor = api.E7.CallerImpl$a.$allocate();
                    oA3 = ((api.D7.KFunctionImpl) self).getBoundReceiver();
                    ((api.E7.CallerImpl$a) descriptor).$init(member, oA3);
                    block = 8; continue;
                case 4:
                    descriptor = api.E7.CallerImpl$b.$allocate();
                    ((api.E7.CallerImpl$b) descriptor).$init(member);
                    block = 8; continue;
                case 5:
                    iA2 = ((api.D7.KFunctionImpl) self).isBound();
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    descriptor = api.E7.CallerImpl$c.$allocate();
                    oA3 = ((api.D7.KFunctionImpl) self).getBoundReceiver();
                    ((api.E7.CallerImpl$c) descriptor).$init(member, oA3);
                    block = 8; continue;
                case 7:
                    descriptor = api.E7.CallerImpl$e.$allocate();
                    ((api.E7.CallerImpl$e) descriptor).$init(member);
                case 8:
                    return descriptor;
            }
        }
    }

    /** P(Ljava/lang/reflect/Method;)LE7/f$h; */
    public static Object P(Object self, Object member) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.D7.KFunctionImpl) self).isBound();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.E7.CallerImpl$h$a.$allocate();
                    o1 = ((api.D7.KFunctionImpl) self).getBoundReceiver();
                    ((api.E7.CallerImpl$h$a) o0).$init(member, o1);
                    block = 3; continue;
                case 2:
                    o0 = api.E7.CallerImpl$h$e.$allocate();
                    ((api.E7.CallerImpl$h$e) o0).$init(member);
                case 3:
                    return o0;
            }
        }
    }

    /** Q(Ljava/lang/reflect/Method;)LE7/f$h; */
    public static Object Q(Object self, Object member) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.D7.KFunctionImpl) self).isBound();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.E7.CallerImpl$h$b.$allocate();
                    ((api.E7.CallerImpl$h$b) o0).$init(member);
                    block = 3; continue;
                case 2:
                    o0 = api.E7.CallerImpl$h$f.$allocate();
                    ((api.E7.CallerImpl$h$f) o0).$init(member);
                case 3:
                    return o0;
            }
        }
    }

    /** R(Ljava/lang/reflect/Method;)LE7/f$h; */
    public static Object R(Object self, Object member) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.D7.KFunctionImpl) self).isBound();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.E7.CallerImpl$h$c.$allocate();
                    o1 = ((api.D7.KFunctionImpl) self).getBoundReceiver();
                    ((api.E7.CallerImpl$h$c) o0).$init(member, o1);
                    block = 3; continue;
                case 2:
                    o0 = api.E7.CallerImpl$h$g.$allocate();
                    ((api.E7.CallerImpl$h$g) o0).$init(member);
                case 3:
                    return o0;
            }
        }
    }

    /** T()LJ7/y; */
    public static Object T(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.D7.KFunctionImpl) self).descriptor;
        o1 = api.D7.KFunctionImpl.t;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.D7.ReflectProperties$b) o0).b(self, o1);
        o1 = "getValue(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.J7.FunctionDescriptor.class);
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
                    other = api.D7.N.c(other);
                    i0 = 0;
                    o0 = null;
                    if (other != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = ((api.D7.KFunctionImpl) self).getContainer();
                    o2 = ((api.D7.KFunctionImpl) other).getContainer();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    if (i1 == 0) { block = 7; continue; }
                case 3:
                    o1 = ((api.D7.KFunctionImpl) self).getName();
                    o2 = ((api.D7.KFunctionImpl) other).getName();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.D7.KFunctionImpl) self).signature;
                    o2 = ((api.D7.KFunctionImpl) other).signature;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.D7.KFunctionImpl) self).rawBoundReceiver;
                    other = ((api.D7.KFunctionImpl) other).rawBoundReceiver;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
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
        o0 = ((api.D7.KFunctionImpl) self).getCaller();
        i0 = api.E7.Caller$g.a(o0);
        return i0;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.D7.KFunctionImpl) self).T();
        o0 = ((api.J7.Named) o0).getName();
        o0 = ((api.i8.Name) o0).d();
        o1 = "asString(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.D7.KFunctionImpl) self).getContainer();
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.D7.KFunctionImpl) self).getName();
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.D7.KFunctionImpl) self).signature;
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.D7.FunctionWithAllInvokes$a.a(self);
        return o0;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$2(Object self, Object arg1) throws Throwable {
        arg1 = api.D7.FunctionWithAllInvokes$a.b(self, arg1);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$3(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.D7.FunctionWithAllInvokes$a.c(self, arg1, arg2);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.D7.FunctionWithAllInvokes$a.d(self, arg1, arg2, arg3);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$5(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = api.D7.FunctionWithAllInvokes$a.e(self, arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$6(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        arg1 = api.D7.FunctionWithAllInvokes$a.f(self, arg1, arg2, arg3, arg4, arg5, arg6);
        return arg1;
    }

    /** isExternal()Z */
    public static int isExternal(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.D7.KFunctionImpl) self).T();
        i0 = ((api.J7.MemberDescriptor) o0).isExternal();
        return i0;
    }

    /** isInfix()Z */
    public static int isInfix(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.D7.KFunctionImpl) self).T();
        i0 = ((api.J7.FunctionDescriptor) o0).isInfix();
        return i0;
    }

    /** isInline()Z */
    public static int isInline(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.D7.KFunctionImpl) self).T();
        i0 = ((api.J7.FunctionDescriptor) o0).isInline();
        return i0;
    }

    /** isOperator()Z */
    public static int isOperator(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.D7.KFunctionImpl) self).T();
        i0 = ((api.J7.FunctionDescriptor) o0).isOperator();
        return i0;
    }

    /** isSuspend()Z */
    public static int isSuspend(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.D7.KFunctionImpl) self).T();
        i0 = ((api.J7.FunctionDescriptor) o0).isSuspend();
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.D7.ReflectionObjectRenderer.a;
        o1 = ((api.D7.KFunctionImpl) self).T();
        o0 = ((api.D7.ReflectionObjectRenderer) o0).d(o1);
        return o0;
    }
}

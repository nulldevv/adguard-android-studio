package lowered.L6;

/** KPropertyImpl.kt (L6.A) */
public abstract class KPropertyImpl$A {
    /** LL6/A$b; */
    public static Object t;
    /** Ljava/lang/Object; */
    public static Object u;
    /** LL6/n; */
    public Object container;
    public String name;
    public String signature;
    /** Ljava/lang/Object; */
    public Object rawBoundReceiver;
    /** Lm6/g; */
    public Object _javaField;
    /** LL6/H$a; */
    public Object _descriptor;

    /** N()LL6/A$c; */
    public abstract Object getGetter();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.L6.KPropertyImpl$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.L6.KPropertyImpl$b) o0).$init(o1);
        api.L6.KPropertyImpl$A.t = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.L6.KPropertyImpl$A.u = o0;
        return;
    }

    /** <init>(LL6/n;LR6/V;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = "container";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "descriptor";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = ((api.R6.Named) arg2).getName();
        o3 = ((api.q7.Name) o0).e();
        o0 = "asString(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o3, o0);
        o0 = api.L6.RuntimeTypeMapper$K.a;
        o0 = ((api.L6.RuntimeTypeMapper$K) o0).f(arg2);
        o4 = ((api.L6.RuntimeTypeMapper$i) o0).a();
        o6 = api.kotlin.jvm.internal.CallableReference.NO_RECEIVER;
        o1 = self;
        o2 = arg1;
        o5 = arg2;
        ((api.L6.KPropertyImpl$A) o1).$init(o2, o3, o4, o5, o6);
        return;
    }

    /** <init>(LL6/n;Ljava/lang/String;Ljava/lang/String;LR6/V;Ljava/lang/Object;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.L6.KCallableImpl) self).$init();
        ((api.L6.KPropertyImpl$A) self).container = arg1;
        ((api.L6.KPropertyImpl$A) self).name = arg2;
        ((api.L6.KPropertyImpl$A) self).signature = arg3;
        ((api.L6.KPropertyImpl$A) self).rawBoundReceiver = arg5;
        arg1 = api.m6.Lazy$k.PUBLICATION;
        arg2 = api.L6.KPropertyImpl$f.$allocate();
        ((api.L6.KPropertyImpl$f) arg2).$init(self);
        arg1 = api.m6.h.b(arg1, arg2);
        ((api.L6.KPropertyImpl$A) self)._javaField = arg1;
        arg1 = api.L6.KPropertyImpl$e.$allocate();
        ((api.L6.KPropertyImpl$e) arg1).$init(self);
        arg1 = api.L6.ReflectProperties.c(arg4, arg1);
        arg2 = "lazySoft(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, arg2);
        ((api.L6.KPropertyImpl$A) self)._descriptor = arg1;
        return;
    }

    /** <init>(LL6/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V */
    public static void initialize$3(Object self, Object container, Object name, Object signature, Object boundReceiver) throws Throwable {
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
        ((api.L6.KPropertyImpl$A) o1).$init(o2, o3, o4, o5, o6);
        return;
    }

    /** C()LM6/e; */
    public static Object getCaller(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KPropertyImpl$A) self).getGetter();
        o0 = ((api.L6.KPropertyImpl$c) o0).getCaller();
        return o0;
    }

    /** D()LL6/n; */
    public static Object getContainer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KPropertyImpl$A) self).container;
        return o0;
    }

    /** E()LM6/e; */
    public static Object getDefaultCaller(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KPropertyImpl$A) self).getGetter();
        o0 = ((api.L6.KPropertyImpl$a) o0).E();
        return o0;
    }

    /** F()LR6/b; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KPropertyImpl$A) self).M();
        return o0;
    }

    /** I()Z */
    public static int isBound(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.L6.KPropertyImpl$A) self).rawBoundReceiver;
        o1 = api.kotlin.jvm.internal.CallableReference.NO_RECEIVER;
        i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
        i0 = i0 ^ 1;
        return i0;
    }

    /** J()Ljava/lang/reflect/Member; */
    public static Object J(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L6.KPropertyImpl$A) self).M();
                    i0 = ((api.R6.VariableDescriptorWithAccessors) o0).L();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = api.L6.RuntimeTypeMapper$K.a;
                    o2 = ((api.L6.KPropertyImpl$A) self).M();
                    o0 = ((api.L6.RuntimeTypeMapper$K) o0).f(o2);
                    i2 = (o0 instanceof api.L6.RuntimeTypeMapper$c$i$c ? 1 : 0);
                    if (i2 == 0) { block = 9; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.L6.RuntimeTypeMapper$c$i$c.class);
                    o2 = ((api.L6.RuntimeTypeMapper$c$i$c) o0).f();
                    i2 = ((api.o7.JvmProtoBuf$d) o2).E();
                    if (i2 == 0) { block = 9; continue; }
                case 4:
                    o2 = ((api.L6.RuntimeTypeMapper$c$i$c) o0).f();
                    o2 = ((api.o7.JvmProtoBuf$d) o2).z();
                    i3 = ((api.o7.JvmProtoBuf$c) o2).z();
                    if (i3 == 0) { block = 8; continue; }
                case 5:
                    i3 = ((api.o7.JvmProtoBuf$c) o2).y();
                    if (i3 != 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o1 = ((api.L6.RuntimeTypeMapper$c$i$c) o0).d();
                    i3 = ((api.o7.JvmProtoBuf$c) o2).x();
                    o1 = ((api.n7.NameResolver) o1).getString(i3);
                    o0 = ((api.L6.RuntimeTypeMapper$c$i$c) o0).d();
                    i2 = ((api.o7.JvmProtoBuf$c) o2).w();
                    o0 = ((api.n7.NameResolver) o0).getString(i2);
                    o2 = ((api.L6.KPropertyImpl$A) self).getContainer();
                    o0 = ((api.L6.KDeclarationContainerImpl) o2).A(o1, o0);
                    return o0;
                case 8:
                    return o1;
                case 9:
                    o0 = ((api.L6.KPropertyImpl$A) self).getJavaField();
                    return o0;
            }
        }
    }

    /** K()Ljava/lang/Object; */
    public static Object getBoundReceiver(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L6.KPropertyImpl$A) self).rawBoundReceiver;
        o1 = ((api.L6.KPropertyImpl$A) self).M();
        o0 = api.M6.ValueClassAwareCaller$k.g(o0, o1);
        return o0;
    }

    /** L(Ljava/lang/reflect/Member;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object L(Object self, Object fieldOrMethod, Object receiver1, Object receiver2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.L6.KPropertyImpl$A.u;
                        if (receiver1 == o0) { block = 2; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 1:
                    try {
                        if (receiver2 != o0) { block = 3; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.L6.KPropertyImpl$A) self).M();
                        o1 = ((api.R6.CallableDescriptor) o1).h0();
                        if (o1 == null) { block = 41; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        i1 = ((api.L6.KPropertyImpl$A) self).isBound();
                        if (i1 == 0) { block = 6; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.L6.KPropertyImpl$A) self).getBoundReceiver();
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        fieldOrMethod = caughtError;
                        block = 42; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o1 = receiver1;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        i2 = 0;
                        o2 = null;
                        if (o1 == o0) { block = 9; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        o1 = o2;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        i3 = ((api.L6.KPropertyImpl$A) self).isBound();
                        if (i3 == 0) { block = 12; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        block = 13; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        receiver1 = receiver2;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    try {
                        if (receiver1 == o0) { block = 15; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    try {
                        block = 16; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 15:
                    try {
                        receiver1 = o2;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 16:
                    try {
                        iA3 = (fieldOrMethod instanceof api.java.lang.reflect.AccessibleObject ? 1 : 0);
                        if (iA3 == 0) { block = 18; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 17:
                    try {
                        receiver2 = fieldOrMethod;
                        receiver2 = bridge.Runtime.cast(receiver2, api.java.lang.reflect.AccessibleObject.class);
                        block = 19; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 18:
                    try {
                        receiver2 = o2;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 19:
                    try {
                        if (receiver2 != null) { block = 21; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 20:
                    try {
                        block = 22; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 21:
                    try {
                        i0 = api.K6.KCallablesJvm.isAccessible(self);
                        ((api.java.lang.reflect.AccessibleObject) receiver2).setAccessible(i0);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 22:
                    try {
                        if (fieldOrMethod != null) { block = 24; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 23:
                    try {
                        block = 39; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 24:
                    try {
                        iA3 = (fieldOrMethod instanceof api.java.lang.reflect.Field ? 1 : 0);
                        if (iA3 == 0) { block = 26; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 25:
                    try {
                        fieldOrMethod = bridge.Runtime.cast(fieldOrMethod, api.java.lang.reflect.Field.class);
                        o2 = ((api.java.lang.reflect.Field) fieldOrMethod).get(o1);
                        block = 39; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 26:
                    try {
                        iA3 = (fieldOrMethod instanceof api.java.lang.reflect.Method ? 1 : 0);
                        if (iA3 == 0) { block = 40; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 27:
                    try {
                        receiver2 = fieldOrMethod;
                        receiver2 = bridge.Runtime.cast(receiver2, api.java.lang.reflect.Method.class);
                        receiver2 = ((api.java.lang.reflect.Method) receiver2).getParameterTypes();
                        iA3 = java.lang.reflect.Array.getLength(receiver2);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 28:
                    if (iA3 == 0) { block = 38; continue; }
                case 29:
                    o0 = "get(...)";
                    i3 = 1;
                    if (iA3 == i3) { block = 35; continue; }
                case 30:
                    i4 = 2;
                    if (iA3 != i4) { block = 34; continue; }
                case 31:
                    try {
                        receiver2 = fieldOrMethod;
                        receiver2 = bridge.Runtime.cast(receiver2, api.java.lang.reflect.Method.class);
                        if (receiver1 != null) { block = 33; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 32:
                    try {
                        fieldOrMethod = bridge.Runtime.cast(fieldOrMethod, api.java.lang.reflect.Method.class);
                        fieldOrMethod = ((api.java.lang.reflect.Method) fieldOrMethod).getParameterTypes();
                        fieldOrMethod = ((Object[]) fieldOrMethod)[i3];
                        api.kotlin.jvm.internal.Intrinsics.e(fieldOrMethod, o0);
                        receiver1 = api.L6.N.g(fieldOrMethod);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 33:
                    try {
                        fieldOrMethod = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) receiver1};
                        o2 = ((api.java.lang.reflect.Method) receiver2).invoke(o2, fieldOrMethod);
                        block = 39; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 34:
                    try {
                        receiver1 = api.java.lang.AssertionError.$allocate();
                        receiver2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) receiver2).$init();
                        o0 = "delegate method ";
                        ((api.java.lang.StringBuilder) receiver2).append(o0);
                        ((api.java.lang.StringBuilder) receiver2).append$2(fieldOrMethod);
                        fieldOrMethod = " should take 0, 1, or 2 parameters";
                        ((api.java.lang.StringBuilder) receiver2).append(fieldOrMethod);
                        fieldOrMethod = ((api.java.lang.StringBuilder) receiver2).$toString();
                        ((api.java.lang.AssertionError) receiver1).$init(fieldOrMethod);
                        throw (Throwable) receiver1;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 35:
                    try {
                        receiver1 = fieldOrMethod;
                        receiver1 = bridge.Runtime.cast(receiver1, api.java.lang.reflect.Method.class);
                        if (o1 != null) { block = 37; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 36:
                    try {
                        fieldOrMethod = bridge.Runtime.cast(fieldOrMethod, api.java.lang.reflect.Method.class);
                        fieldOrMethod = ((api.java.lang.reflect.Method) fieldOrMethod).getParameterTypes();
                        iA3 = 0;
                        receiver2 = null;
                        fieldOrMethod = ((Object[]) fieldOrMethod)[iA3];
                        api.kotlin.jvm.internal.Intrinsics.e(fieldOrMethod, o0);
                        o1 = api.L6.N.g(fieldOrMethod);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 37:
                    try {
                        fieldOrMethod = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                        o2 = ((api.java.lang.reflect.Method) receiver1).invoke(o2, fieldOrMethod);
                        block = 39; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 38:
                    try {
                        fieldOrMethod = bridge.Runtime.cast(fieldOrMethod, api.java.lang.reflect.Method.class);
                        o2 = ((api.java.lang.reflect.Method) fieldOrMethod).invoke(o2, o2);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 39:
                    try {
                        return o2;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 40:
                    try {
                        receiver1 = api.java.lang.AssertionError.$allocate();
                        receiver2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) receiver2).$init();
                        o0 = "delegate field/method ";
                        ((api.java.lang.StringBuilder) receiver2).append(o0);
                        ((api.java.lang.StringBuilder) receiver2).append$2(fieldOrMethod);
                        fieldOrMethod = " neither field nor method";
                        ((api.java.lang.StringBuilder) receiver2).append(fieldOrMethod);
                        fieldOrMethod = ((api.java.lang.StringBuilder) receiver2).$toString();
                        ((api.java.lang.AssertionError) receiver1).$init(fieldOrMethod);
                        throw (Throwable) receiver1;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 41:
                    try {
                        fieldOrMethod = api.java.lang.RuntimeException.$allocate();
                        receiver1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) receiver1).$init();
                        iA3 = 39;
                        ((api.java.lang.StringBuilder) receiver1).append$2(iA3);
                        ((api.java.lang.StringBuilder) receiver1).append$2(self);
                        receiver2 = "\' is not an extension property and thus getExtensionDelegate() is not going to work, use getDelegate() instead";
                        ((api.java.lang.StringBuilder) receiver1).append(receiver2);
                        receiver1 = ((api.java.lang.StringBuilder) receiver1).$toString();
                        ((api.java.lang.RuntimeException) fieldOrMethod).$init(receiver1);
                        throw (Throwable) fieldOrMethod;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 42:
                    receiver1 = api.J6.b.$allocate();
                    ((api.J6.b) receiver1).$init(fieldOrMethod);
                    throw (Throwable) receiver1;
            }
        }
    }

    /** M()LR6/V; */
    public static Object M(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L6.KPropertyImpl$A) self)._descriptor;
        o0 = ((api.L6.ReflectProperties$a) o0).invoke();
        o1 = "invoke(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.R6.PropertyDescriptor.class);
        return o0;
    }

    /** O()Ljava/lang/reflect/Field; */
    public static Object getJavaField(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KPropertyImpl$A) self)._javaField;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Field.class);
        return o0;
    }

    /** P()Ljava/lang/String; */
    public static Object getSignature(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KPropertyImpl$A) self).signature;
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
                    other = api.L6.N.d(other);
                    i0 = 0;
                    o0 = null;
                    if (other != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = ((api.L6.KPropertyImpl$A) self).getContainer();
                    o2 = ((api.L6.KPropertyImpl$A) other).getContainer();
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i1 == 0) { block = 7; continue; }
                case 3:
                    o1 = ((api.L6.KPropertyImpl$A) self).getName();
                    o2 = ((api.L6.KPropertyImpl$A) other).getName();
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.L6.KPropertyImpl$A) self).signature;
                    o2 = ((api.L6.KPropertyImpl$A) other).signature;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.L6.KPropertyImpl$A) self).rawBoundReceiver;
                    other = ((api.L6.KPropertyImpl$A) other).rawBoundReceiver;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o1, other);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    i0 = 1;
                case 7:
                    return i0;
            }
        }
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KPropertyImpl$A) self).name;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.L6.KPropertyImpl$A) self).getContainer();
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.L6.KPropertyImpl$A) self).getName();
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.L6.KPropertyImpl$A) self).signature;
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** isConst()Z */
    public static int isConst(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.L6.KPropertyImpl$A) self).M();
        i0 = ((api.R6.VariableDescriptor) o0).isConst();
        return i0;
    }

    /** isLateinit()Z */
    public static int isLateinit(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.L6.KPropertyImpl$A) self).M();
        i0 = ((api.R6.VariableDescriptor) o0).o0();
        return i0;
    }

    /** isSuspend()Z */
    public static int isSuspend(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.L6.ReflectionObjectRenderer.a;
        o1 = ((api.L6.KPropertyImpl$A) self).M();
        o0 = ((api.L6.ReflectionObjectRenderer) o0).g(o1);
        return o0;
    }
}

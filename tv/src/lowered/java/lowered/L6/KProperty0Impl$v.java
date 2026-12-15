package lowered.L6;

/** KProperty0Impl.kt (L6.v) */
public final class KProperty0Impl$v {
    /** Lm6/g; */
    public Object _getter;
    /** Lm6/g; */
    public Object delegateValue;

    /** <init>(LL6/n;LR6/V;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "container";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "descriptor";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        ((api.L6.KPropertyImpl$A) self).$init(arg1, arg2);
        arg1 = api.m6.Lazy$k.PUBLICATION;
        arg2 = api.L6.KProperty0Impl$b$v$b.$allocate();
        ((api.L6.KProperty0Impl$b$v$b) arg2).$init(self);
        arg2 = api.m6.h.b(arg1, arg2);
        ((api.L6.KProperty0Impl$v) self)._getter = arg2;
        arg2 = api.L6.KProperty0Impl$c.$allocate();
        ((api.L6.KProperty0Impl$c) arg2).$init(self);
        arg1 = api.m6.h.b(arg1, arg2);
        ((api.L6.KProperty0Impl$v) self).delegateValue = arg1;
        return;
    }

    /** <init>(LL6/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V */
    public static void initialize$2(Object self, Object container, Object name, Object signature, Object boundReceiver) throws Throwable {
        Object o0 = null;
        o0 = "container";
        api.kotlin.jvm.internal.Intrinsics.f(container, o0);
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(name, o0);
        o0 = "signature";
        api.kotlin.jvm.internal.Intrinsics.f(signature, o0);
        ((api.L6.KPropertyImpl$A) self).$init(container, name, signature, boundReceiver);
        container = api.m6.Lazy$k.PUBLICATION;
        name = api.L6.KProperty0Impl$b$v$b.$allocate();
        ((api.L6.KProperty0Impl$b$v$b) name).$init(self);
        name = api.m6.h.b(container, name);
        ((api.L6.KProperty0Impl$v) self)._getter = name;
        name = api.L6.KProperty0Impl$c.$allocate();
        ((api.L6.KProperty0Impl$c) name).$init(self);
        container = api.m6.h.b(container, name);
        ((api.L6.KProperty0Impl$v) self).delegateValue = container;
        return;
    }

    /** N()LL6/A$c; */
    public static Object N(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KProperty0Impl$v) self).getGetter();
        return o0;
    }

    /** Q()LL6/v$a; */
    public static Object getGetter2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KProperty0Impl$v) self)._getter;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.L6.KProperty0Impl$a$v$a.class);
        return o0;
    }

    /** get()Ljava/lang/Object; */
    public static Object get(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.L6.KProperty0Impl$v) self).getGetter();
        i1 = 0;
        o1 = null;
        o1 = new api.java.lang.Object[i1];
        o0 = ((api.L6.KCallableImpl) o0).call(o1);
        return o0;
    }

    /** getDelegate()Ljava/lang/Object; */
    public static Object getDelegate(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KProperty0Impl$v) self).delegateValue;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        return o0;
    }

    /** getGetter()LI6/k$b; */
    public static Object getGetter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KProperty0Impl$v) self).getGetter();
        return o0;
    }

    /** getGetter()LI6/l$a; */
    public static Object getGetter$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KProperty0Impl$v) self).getGetter();
        return o0;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KProperty0Impl$v) self).get();
        return o0;
    }
}

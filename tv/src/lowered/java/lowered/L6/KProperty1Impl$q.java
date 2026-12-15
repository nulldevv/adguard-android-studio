package lowered.L6;

/** KProperty1Impl.kt (L6.q) */
public final class KProperty1Impl$q {
    /** Lm6/g; */
    public Object _setter;

    /** <init>(LL6/n;LR6/V;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "container";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "descriptor";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        ((api.L6.KProperty1Impl$w) self).$init(arg1, arg2);
        arg1 = api.m6.Lazy$k.PUBLICATION;
        arg2 = api.L6.KProperty1Impl$b$q$b.$allocate();
        ((api.L6.KProperty1Impl$b$q$b) arg2).$init(self);
        arg1 = api.m6.h.b(arg1, arg2);
        ((api.L6.KProperty1Impl$q) self)._setter = arg1;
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
        ((api.L6.KProperty1Impl$w) self).$init(container, name, signature, boundReceiver);
        container = api.m6.Lazy$k.PUBLICATION;
        name = api.L6.KProperty1Impl$b$q$b.$allocate();
        ((api.L6.KProperty1Impl$b$q$b) name).$init(self);
        container = api.m6.h.b(container, name);
        ((api.L6.KProperty1Impl$q) self)._setter = container;
        return;
    }

    /** R()LL6/q$a; */
    public static Object getSetter2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KProperty1Impl$q) self)._setter;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.L6.KProperty1Impl$a$q$a.class);
        return o0;
    }

    /** getSetter()LI6/g$a; */
    public static Object getSetter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KProperty1Impl$q) self).getSetter();
        return o0;
    }

    /** getSetter()LI6/i$a; */
    public static Object getSetter$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KProperty1Impl$q) self).getSetter();
        return o0;
    }

    /** set(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void set(Object self, Object receiver, Object value) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KProperty1Impl$q) self).getSetter();
        receiver = new api.java.lang.Object[] {(api.java.lang.Object) receiver, (api.java.lang.Object) value};
        ((api.L6.KCallableImpl) o0).call(receiver);
        return;
    }
}

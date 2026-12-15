package lowered.D7;

/** KProperty1Impl.kt (D7.q) */
public final class KProperty1Impl$q {
    /** Le7/g; */
    public Object _setter;

    /** <init>(LD7/n;LJ7/V;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "container";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "descriptor";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.D7.KProperty1Impl$w) self).$init(arg1, arg2);
        arg1 = api.e7.Lazy$k.PUBLICATION;
        arg2 = api.D7.KProperty1Impl$b$q$b.$allocate();
        ((api.D7.KProperty1Impl$b$q$b) arg2).$init(self);
        arg1 = api.e7.h.a(arg1, arg2);
        ((api.D7.KProperty1Impl$q) self)._setter = arg1;
        return;
    }

    /** <init>(LD7/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V */
    public static void initialize$2(Object self, Object container, Object name, Object signature, Object boundReceiver) throws Throwable {
        Object o0 = null;
        o0 = "container";
        api.kotlin.jvm.internal.Intrinsics.g(container, o0);
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = "signature";
        api.kotlin.jvm.internal.Intrinsics.g(signature, o0);
        ((api.D7.KProperty1Impl$w) self).$init(container, name, signature, boundReceiver);
        container = api.e7.Lazy$k.PUBLICATION;
        name = api.D7.KProperty1Impl$b$q$b.$allocate();
        ((api.D7.KProperty1Impl$b$q$b) name).$init(self);
        container = api.e7.h.a(container, name);
        ((api.D7.KProperty1Impl$q) self)._setter = container;
        return;
    }

    /** R()LD7/q$a; */
    public static Object getSetter2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KProperty1Impl$q) self)._setter;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D7.KProperty1Impl$a$q$a.class);
        return o0;
    }

    /** getSetter()LA7/g$a; */
    public static Object getSetter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KProperty1Impl$q) self).getSetter();
        return o0;
    }

    /** getSetter()LA7/i$a; */
    public static Object getSetter$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KProperty1Impl$q) self).getSetter();
        return o0;
    }

    /** set(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void set(Object self, Object receiver, Object value) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KProperty1Impl$q) self).getSetter();
        receiver = new api.java.lang.Object[] {(api.java.lang.Object) receiver, (api.java.lang.Object) value};
        ((api.D7.KCallableImpl) o0).call(receiver);
        return;
    }
}

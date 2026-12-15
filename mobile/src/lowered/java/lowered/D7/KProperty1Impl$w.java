package lowered.D7;

/** KProperty1Impl.kt (D7.w) */
public final class KProperty1Impl$w {
    /** Le7/g; */
    public Object _getter;
    /** Le7/g; */
    public Object delegateSource;

    /** <init>(LD7/n;LJ7/V;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "container";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "descriptor";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.D7.KPropertyImpl$A) self).$init(arg1, arg2);
        arg1 = api.e7.Lazy$k.PUBLICATION;
        arg2 = api.D7.KProperty1Impl$b$w$b.$allocate();
        ((api.D7.KProperty1Impl$b$w$b) arg2).$init(self);
        arg2 = api.e7.h.a(arg1, arg2);
        ((api.D7.KProperty1Impl$w) self)._getter = arg2;
        arg2 = api.D7.KProperty1Impl$c.$allocate();
        ((api.D7.KProperty1Impl$c) arg2).$init(self);
        arg1 = api.e7.h.a(arg1, arg2);
        ((api.D7.KProperty1Impl$w) self).delegateSource = arg1;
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
        ((api.D7.KPropertyImpl$A) self).$init(container, name, signature, boundReceiver);
        container = api.e7.Lazy$k.PUBLICATION;
        name = api.D7.KProperty1Impl$b$w$b.$allocate();
        ((api.D7.KProperty1Impl$b$w$b) name).$init(self);
        name = api.e7.h.a(container, name);
        ((api.D7.KProperty1Impl$w) self)._getter = name;
        name = api.D7.KProperty1Impl$c.$allocate();
        ((api.D7.KProperty1Impl$c) name).$init(self);
        container = api.e7.h.a(container, name);
        ((api.D7.KProperty1Impl$w) self).delegateSource = container;
        return;
    }

    /** N()LD7/A$c; */
    public static Object N(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KProperty1Impl$w) self).getGetter();
        return o0;
    }

    /** Q()LD7/w$a; */
    public static Object getGetter2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KProperty1Impl$w) self)._getter;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D7.KProperty1Impl$a$w$a.class);
        return o0;
    }

    /** get(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object get(Object self, Object receiver) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KProperty1Impl$w) self).getGetter();
        receiver = new api.java.lang.Object[] {(api.java.lang.Object) receiver};
        receiver = ((api.D7.KCallableImpl) o0).call(receiver);
        return receiver;
    }

    /** getDelegate(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object getDelegate(Object self, Object receiver) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.D7.KProperty1Impl$w) self).delegateSource;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Member.class);
        i1 = 0;
        o1 = null;
        receiver = ((api.D7.KPropertyImpl$A) self).L(o0, receiver, o1);
        return receiver;
    }

    /** getGetter()LA7/k$b; */
    public static Object getGetter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KProperty1Impl$w) self).getGetter();
        return o0;
    }

    /** getGetter()LA7/m$a; */
    public static Object getGetter$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KProperty1Impl$w) self).getGetter();
        return o0;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object receiver) throws Throwable {
        receiver = ((api.D7.KProperty1Impl$w) self).get(receiver);
        return receiver;
    }
}

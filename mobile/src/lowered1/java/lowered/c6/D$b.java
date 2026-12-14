package lowered.c6;

/** c6.D$b */
public final class D$b {
    /** Lc6/D; */
    public Object b;

    /** <init>(Lc6/D;Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.c6.D$b) self).b = arg1;
        ((api.j6.d$a) self).$init(arg2);
        return;
    }

    /** a(Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o6.L.class);
        arg1 = ((api.c6.D$b) self).f(arg1);
        return arg1;
    }

    /** d(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object d(Object self, Object arg1) throws Throwable {
        arg1 = ((api.c6.D$b) self).g(arg1);
        return arg1;
    }

    /** e(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o6.L.class);
        ((api.c6.D$b) self).h(arg1);
        return;
    }

    /** f(Lo6/L;)Lo6/K; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.o6.K.a0();
        arg1 = ((api.o6.K$b) o0).y(arg1);
        o0 = ((api.c6.D$b) self).b;
        i0 = ((api.c6.D) o0).k();
        arg1 = ((api.o6.K$b) arg1).z(i0);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.y$a) arg1).n();
        arg1 = bridge.Runtime.cast(arg1, api.o6.K.class);
        return arg1;
    }

    /** g(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/L; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.p.b();
        arg1 = api.o6.L.Y(arg1, o0);
        return arg1;
    }

    /** h(Lo6/L;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        return;
    }
}

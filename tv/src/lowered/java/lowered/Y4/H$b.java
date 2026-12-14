package lowered.Y4;

/** Y4.H$b */
public final class H$b {
    /** LY4/H; */
    public Object b;

    /** <init>(LY4/H;Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.Y4.H$b) self).b = arg1;
        ((api.f5.d$a) self).$init(arg2);
        return;
    }

    /** a(Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.k5.S.class);
        arg1 = ((api.Y4.H$b) self).f(arg1);
        return arg1;
    }

    /** c()Ljava/util/Map; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        o1 = api.f5.d$a$a.$allocate();
        o2 = api.k5.S.W();
        o3 = api.X4.l$b.TINK;
        ((api.f5.d$a$a) o1).$init(o2, o3);
        o2 = "XCHACHA20_POLY1305";
        ((api.java.util.Map) o0).put(o2, o1);
        o1 = api.f5.d$a$a.$allocate();
        o2 = api.k5.S.W();
        o3 = api.X4.l$b.RAW;
        ((api.f5.d$a$a) o1).$init(o2, o3);
        o2 = "XCHACHA20_POLY1305_RAW";
        ((api.java.util.Map) o0).put(o2, o1);
        o0 = api.java.util.Collections.unmodifiableMap(o0);
        return o0;
    }

    /** d(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object d(Object self, Object arg1) throws Throwable {
        arg1 = ((api.Y4.H$b) self).g(arg1);
        return arg1;
    }

    /** e(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.k5.S.class);
        ((api.Y4.H$b) self).h(arg1);
        return;
    }

    /** f(Lk5/S;)Lk5/Q; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = api.k5.Q.a0();
        o0 = ((api.Y4.H$b) self).b;
        i0 = ((api.Y4.H) o0).k();
        arg1 = ((api.k5.Q$b) arg1).z(i0);
        i0 = 32;
        o0 = api.m5.t.c(i0);
        o0 = api.com.google.crypto.tink.shaded.protobuf.h.e(o0);
        arg1 = ((api.k5.Q$b) arg1).y(o0);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.y$a) arg1).n();
        arg1 = bridge.Runtime.cast(arg1, api.k5.Q.class);
        return arg1;
    }

    /** g(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/S; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.p.b();
        arg1 = api.k5.S.X(arg1, o0);
        return arg1;
    }

    /** h(Lk5/S;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        return;
    }
}

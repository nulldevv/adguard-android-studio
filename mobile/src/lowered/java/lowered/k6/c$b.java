package lowered.k6;

/** k6.c$b */
public final class c$b {
    /** Lk6/c; */
    public Object b;

    /** <init>(Lk6/c;Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.k6.c$b) self).b = arg1;
        ((api.j6.d$a) self).$init(arg2);
        return;
    }

    /** a(Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o6.b.class);
        arg1 = ((api.k6.c$b) self).f(arg1);
        return arg1;
    }

    /** c()Ljava/util/Map; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i3 = 0, i5 = 0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        o1 = api.j6.d$a$a.$allocate();
        o2 = api.o6.b.a0();
        i3 = 32;
        o2 = ((api.o6.b$b) o2).y(i3);
        o4 = api.o6.c.Z();
        i5 = 16;
        o4 = ((api.o6.c$b) o4).y(i5);
        o4 = ((api.com.google.crypto.tink.shaded.protobuf.y$a) o4).n();
        o4 = bridge.Runtime.cast(o4, api.o6.c.class);
        o2 = ((api.o6.b$b) o2).z(o4);
        o2 = ((api.com.google.crypto.tink.shaded.protobuf.y$a) o2).n();
        o2 = bridge.Runtime.cast(o2, api.o6.b.class);
        o4 = api.b6.l$b.TINK;
        ((api.j6.d$a$a) o1).$init(o2, o4);
        o2 = "AES_CMAC";
        ((api.java.util.Map) o0).put(o2, o1);
        o1 = api.j6.d$a$a.$allocate();
        o2 = api.o6.b.a0();
        o2 = ((api.o6.b$b) o2).y(i3);
        o6 = api.o6.c.Z();
        o6 = ((api.o6.c$b) o6).y(i5);
        o6 = ((api.com.google.crypto.tink.shaded.protobuf.y$a) o6).n();
        o6 = bridge.Runtime.cast(o6, api.o6.c.class);
        o2 = ((api.o6.b$b) o2).z(o6);
        o2 = ((api.com.google.crypto.tink.shaded.protobuf.y$a) o2).n();
        o2 = bridge.Runtime.cast(o2, api.o6.b.class);
        ((api.j6.d$a$a) o1).$init(o2, o4);
        o2 = "AES256_CMAC";
        ((api.java.util.Map) o0).put(o2, o1);
        o1 = api.j6.d$a$a.$allocate();
        o2 = api.o6.b.a0();
        o2 = ((api.o6.b$b) o2).y(i3);
        o3 = api.o6.c.Z();
        o3 = ((api.o6.c$b) o3).y(i5);
        o3 = ((api.com.google.crypto.tink.shaded.protobuf.y$a) o3).n();
        o3 = bridge.Runtime.cast(o3, api.o6.c.class);
        o2 = ((api.o6.b$b) o2).z(o3);
        o2 = ((api.com.google.crypto.tink.shaded.protobuf.y$a) o2).n();
        o2 = bridge.Runtime.cast(o2, api.o6.b.class);
        o3 = api.b6.l$b.RAW;
        ((api.j6.d$a$a) o1).$init(o2, o3);
        o2 = "AES256_CMAC_RAW";
        ((api.java.util.Map) o0).put(o2, o1);
        o0 = api.java.util.Collections.unmodifiableMap(o0);
        return o0;
    }

    /** d(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object d(Object self, Object arg1) throws Throwable {
        arg1 = ((api.k6.c$b) self).g(arg1);
        return arg1;
    }

    /** e(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o6.b.class);
        ((api.k6.c$b) self).h(arg1);
        return;
    }

    /** f(Lo6/b;)Lo6/a; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.o6.a.c0();
        i1 = 0;
        o1 = null;
        o0 = ((api.o6.a$b) o0).A(i1);
        i1 = ((api.o6.b) arg1).Y();
        o1 = api.q6.t.c(i1);
        o1 = api.com.google.crypto.tink.shaded.protobuf.h.e(o1);
        o0 = ((api.o6.a$b) o0).y(o1);
        arg1 = ((api.o6.b) arg1).Z();
        arg1 = ((api.o6.a$b) o0).z(arg1);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.y$a) arg1).n();
        arg1 = bridge.Runtime.cast(arg1, api.o6.a.class);
        return arg1;
    }

    /** g(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/b; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.p.b();
        arg1 = api.o6.b.b0(arg1, o0);
        return arg1;
    }

    /** h(Lo6/b;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.o6.b) arg1).Z();
        api.k6.c.k(o0);
        iA1 = ((api.o6.b) arg1).Y();
        api.k6.c.l(iA1);
        return;
    }
}

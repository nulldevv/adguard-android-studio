package lowered.d5;

/** d5.a$b */
public final class a$b {
    /** Ld5/a; */
    public Object b;

    /** <init>(Ld5/a;Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.d5.a$b) self).b = arg1;
        ((api.f5.d$a) self).$init(arg2);
        return;
    }

    /** a(Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.k5.w.class);
        arg1 = ((api.d5.a$b) self).f(arg1);
        return arg1;
    }

    /** c()Ljava/util/Map; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        o1 = api.f5.d$a$a.$allocate();
        o2 = api.k5.w.Y();
        i3 = 64;
        o2 = ((api.k5.w$b) o2).y(i3);
        o2 = ((api.com.google.crypto.tink.shaded.protobuf.y$a) o2).n();
        o2 = bridge.Runtime.cast(o2, api.k5.w.class);
        o4 = api.X4.l$b.TINK;
        ((api.f5.d$a$a) o1).$init(o2, o4);
        o2 = "AES256_SIV";
        ((api.java.util.Map) o0).put(o2, o1);
        o1 = api.f5.d$a$a.$allocate();
        o2 = api.k5.w.Y();
        o2 = ((api.k5.w$b) o2).y(i3);
        o2 = ((api.com.google.crypto.tink.shaded.protobuf.y$a) o2).n();
        o2 = bridge.Runtime.cast(o2, api.k5.w.class);
        o3 = api.X4.l$b.RAW;
        ((api.f5.d$a$a) o1).$init(o2, o3);
        o2 = "AES256_SIV_RAW";
        ((api.java.util.Map) o0).put(o2, o1);
        o0 = api.java.util.Collections.unmodifiableMap(o0);
        return o0;
    }

    /** d(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object d(Object self, Object arg1) throws Throwable {
        arg1 = ((api.d5.a$b) self).g(arg1);
        return arg1;
    }

    /** e(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.k5.w.class);
        ((api.d5.a$b) self).h(arg1);
        return;
    }

    /** f(Lk5/w;)Lk5/v; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        o0 = api.k5.v.a0();
        iA1 = ((api.k5.w) arg1).X();
        arg1 = api.m5.t.c(iA1);
        arg1 = api.com.google.crypto.tink.shaded.protobuf.h.e(arg1);
        arg1 = ((api.k5.v$b) o0).y(arg1);
        o0 = ((api.d5.a$b) self).b;
        i0 = ((api.d5.a) o0).k();
        arg1 = ((api.k5.v$b) arg1).z(i0);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.y$a) arg1).n();
        arg1 = bridge.Runtime.cast(arg1, api.k5.v.class);
        return arg1;
    }

    /** g(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/w; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.p.b();
        arg1 = api.k5.w.Z(arg1, o0);
        return arg1;
    }

    /** h(Lk5/w;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.k5.w) arg1).X();
                    i1 = 64;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.security.InvalidAlgorithmParameterException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "invalid key size: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    iA1 = ((api.k5.w) arg1).X();
                    ((api.java.lang.StringBuilder) o2).append(iA1);
                    arg1 = ". Valid keys must have ";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    ((api.java.lang.StringBuilder) o2).append(i1);
                    arg1 = " bytes.";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.security.InvalidAlgorithmParameterException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }
}

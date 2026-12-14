package lowered.q6;

/** q6.r$a */
public final class r$a {
    /** Lq6/r; */
    public Object a;

    /** <init>(Lq6/r;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.q6.r$a) self).a = arg1;
        ((api.java.lang.ThreadLocal) self).$init();
        return;
    }

    /** a()Ljavax/crypto/Mac; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.q6.k.c;
                        o1 = ((api.q6.r$a) self).a;
                        o1 = api.q6.r.b(o1);
                        o0 = ((api.q6.k) o0).a(o1);
                        o0 = bridge.Runtime.cast(o0, api.javax.crypto.Mac.class);
                        o1 = ((api.q6.r$a) self).a;
                        o1 = api.q6.r.c(o1);
                        ((api.javax.crypto.Mac) o0).init(o1);
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) o1).$init$2(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** initialValue()Ljava/lang/Object; */
    public static Object initialValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q6.r$a) self).a();
        return o0;
    }
}

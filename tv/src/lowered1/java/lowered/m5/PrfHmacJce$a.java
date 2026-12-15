package lowered.m5;

/** PrfHmacJce.java (m5.r$a) */
public final class PrfHmacJce$a {
    /** Lm5/r; */
    public Object a;

    /** <init>(Lm5/r;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.m5.PrfHmacJce$a) self).a = arg1;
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
                        o0 = api.m5.EngineFactory.c;
                        o1 = ((api.m5.PrfHmacJce$a) self).a;
                        o1 = api.m5.PrfHmacJce.b(o1);
                        o0 = ((api.m5.EngineFactory) o0).a(o1);
                        o0 = bridge.Runtime.cast(o0, api.javax.crypto.Mac.class);
                        o1 = ((api.m5.PrfHmacJce$a) self).a;
                        o1 = api.m5.PrfHmacJce.c(o1);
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
        o0 = ((api.m5.PrfHmacJce$a) self).a();
        return o0;
    }
}

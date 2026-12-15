package lowered.m5;

/** EngineFactory.java (m5.k$d) */
public final class EngineFactory$d {
    /** Lm5/l; */
    public Object a;

    /** <init>(Lm5/l;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.m5.EngineFactory$d) self).a = arg1;
        return;
    }

    /** <init>(Lm5/l;Lm5/k$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.m5.EngineFactory$d) self).$init(arg1);
        return;
    }

    /** a(Ljava/lang/String;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "AndroidOpenSSL";
                    o1 = "Conscrypt";
                    o2 = "GmsCore_OpenSSL";
                    o0 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o0, (api.java.lang.String) o1};
                    o0 = api.m5.EngineFactory.b(o0);
                    o0 = ((api.java.util.List) o0).iterator();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.security.Provider.class);
                case 3:
                    try {
                        o3 = ((api.m5.EngineFactory$d) self).a;
                        arg1 = ((api.m5.EngineWrapper) o3).a(arg1, o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return arg1;
                case 5:
                    o2 = caughtError;
                    if (o1 != null) { block = 1; continue; }
                case 6:
                    o1 = o2;
                    block = 1; continue;
                case 7:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "No good Provider found.";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0, o1);
                    throw (Throwable) arg1;
            }
        }
    }
}

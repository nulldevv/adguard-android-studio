package lowered.q6;

/** EngineFactory.java (q6.k$b) */
public final class EngineFactory$b {
    /** Lq6/l; */
    public Object a;

    /** <init>(Lq6/l;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.q6.EngineFactory$b) self).a = arg1;
        return;
    }

    /** <init>(Lq6/l;Lq6/k$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.q6.EngineFactory$b) self).$init(arg1);
        return;
    }

    /** a(Ljava/lang/String;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "GmsCore_OpenSSL";
                    o1 = "AndroidOpenSSL";
                    o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
                    o0 = api.q6.EngineFactory.b(o0);
                    o0 = ((api.java.util.List) o0).iterator();
                    i1 = 0;
                    o1 = null;
                    o2 = o1;
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 7; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.security.Provider.class);
                case 3:
                    try {
                        o4 = ((api.q6.EngineFactory$b) self).a;
                        arg1 = ((api.q6.EngineWrapper) o4).a(arg1, o3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return arg1;
                case 5:
                    o3 = caughtError;
                    if (o2 != null) { block = 1; continue; }
                case 6:
                    o2 = o3;
                    block = 1; continue;
                case 7:
                    o0 = ((api.q6.EngineFactory$b) self).a;
                    arg1 = ((api.q6.EngineWrapper) o0).a(arg1, o1);
                    return arg1;
            }
        }
    }
}

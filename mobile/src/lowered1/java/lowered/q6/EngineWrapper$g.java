package lowered.q6;

/** EngineWrapper.java (q6.l$g) */
public final class EngineWrapper$g {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/String;Ljava/security/Provider;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.q6.EngineWrapper$g) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Ljava/lang/String;Ljava/security/Provider;)Ljava/security/Signature; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.java.security.Signature.getInstance(arg1);
                    return arg1;
                case 2:
                    arg1 = api.java.security.Signature.getInstance(arg1, arg2);
                    return arg1;
            }
        }
    }
}

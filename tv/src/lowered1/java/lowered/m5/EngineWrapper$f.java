package lowered.m5;

/** EngineWrapper.java (m5.l$f) */
public final class EngineWrapper$f {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/String;Ljava/security/Provider;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.m5.EngineWrapper$f) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Ljava/lang/String;Ljava/security/Provider;)Ljava/security/MessageDigest; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.java.security.MessageDigest.getInstance(arg1);
                    return arg1;
                case 2:
                    arg1 = api.java.security.MessageDigest.getInstance(arg1, arg2);
                    return arg1;
            }
        }
    }
}

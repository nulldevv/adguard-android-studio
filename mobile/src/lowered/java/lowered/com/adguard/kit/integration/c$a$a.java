package lowered.com.adguard.kit.integration;

/** com.adguard.kit.integration.c$a$a */
public final class c$a$a {
    /** Landroid/os/IBinder; */
    public Object c;

    /** <init>(Landroid/os/IBinder;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.adguard.kit.integration.c$a$a) self).c = arg1;
        return;
    }

    /** asBinder()Landroid/os/IBinder; */
    public static Object asBinder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.kit.integration.c$a$a) self).c;
        return o0;
    }
}

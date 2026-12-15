package lowered.T0;

/** SamsungPayManager.kt (T0.a$a) */
public final class SamsungPayManager$a {
    /** LT0/a$a; */
    public static Object a;
    /** Ljava/util/Set; */
    public static Object SAMSUNG_PAY_PACKAGE_NAMES;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.T0.SamsungPayManager$a.$allocate();
        ((api.T0.SamsungPayManager$a) o0).$init();
        api.T0.SamsungPayManager$a.a = o0;
        o0 = api.q.SuspiciousApp$h.b;
        o0 = ((api.q.SuspiciousApp) o0).a();
        o1 = api.q.SuspiciousApp$j.b;
        o1 = ((api.q.SuspiciousApp) o1).a();
        o2 = api.q.SuspiciousApp$i.b;
        o2 = ((api.q.SuspiciousApp) o2).a();
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2};
        o0 = api.n6.V.i(o0);
        api.T0.SamsungPayManager$a.SAMSUNG_PAY_PACKAGE_NAMES = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Ljava/util/Set; */
    public static Object getSAMSUNG_PAY_PACKAGE_NAMES(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.T0.SamsungPayManager$a.SAMSUNG_PAY_PACKAGE_NAMES;
        return o0;
    }
}

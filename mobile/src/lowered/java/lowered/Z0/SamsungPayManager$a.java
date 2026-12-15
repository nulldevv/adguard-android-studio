package lowered.Z0;

/** SamsungPayManager.kt (Z0.a$a) */
public final class SamsungPayManager$a {
    /** LZ0/a$a; */
    public static Object a;
    /** Ljava/util/Set; */
    public static Object SAMSUNG_PAY_PACKAGE_NAMES;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.Z0.SamsungPayManager$a.$allocate();
        ((api.Z0.SamsungPayManager$a) o0).$init();
        api.Z0.SamsungPayManager$a.a = o0;
        o0 = api.s.SuspiciousApp$h.b;
        o0 = ((api.s.SuspiciousApp) o0).a();
        o1 = api.s.SuspiciousApp$j.b;
        o1 = ((api.s.SuspiciousApp) o1).a();
        o2 = api.s.SuspiciousApp$i.b;
        o2 = ((api.s.SuspiciousApp) o2).a();
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2};
        o0 = api.f7.V.i(o0);
        api.Z0.SamsungPayManager$a.SAMSUNG_PAY_PACKAGE_NAMES = o0;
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
        o0 = api.Z0.SamsungPayManager$a.SAMSUNG_PAY_PACKAGE_NAMES;
        return o0;
    }
}

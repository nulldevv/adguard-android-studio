package lowered.o2;

/** o2.f0$a$a */
public final class f0$a$a {
    /** Lo2/f0$a$a; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.o2.f0$a$a.$allocate();
        ((api.o2.f0$a$a) o0).$init();
        api.o2.f0$a$a.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.kotlin.jvm.internal.r) self).$init(i0);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.o2.f0$a$a) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.f0.a;
        o0 = api.o2.f0.b(o0);
        ((api.I0.d) o0).Va();
        return;
    }
}

package lowered.o2;

/** o2.d0$b$a$a$b$a */
public final class d0$b$a$a$b$a {
    /** Lo2/d0; */
    public Object e;

    /** <init>(Lo2/d0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.o2.d0$b$a$a$b$a) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.o2.d0$b$a$a$b$a) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.o2.d0$b$a$a$b$a) self).e;
        o0 = api.o2.d0.d(o0);
        o1 = api.J3.h.$allocate();
        o2 = api.z.e.QuitDialog;
        o2 = ((api.z.e) o2).getTitle();
        o3 = api.z.e.SettingsScreen;
        o3 = ((api.z.e) o3).getTitle();
        ((api.J3.h) o1).$init(o2, o3);
        ((api.J3.t) o0).b(o1);
        return;
    }
}

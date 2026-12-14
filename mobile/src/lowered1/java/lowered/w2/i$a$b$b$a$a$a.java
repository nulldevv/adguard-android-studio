package lowered.w2;

/** w2.i$a$b$b$a$a$a */
public final class i$a$b$b$a$a$a {
    /** Landroid/app/Activity; */
    public Object e;
    /** Ly4/p; */
    public Object i;

    /** <init>(Landroid/app/Activity;Ly4/p;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.w2.i$a$b$b$a$a$a) self).e = arg1;
        ((api.w2.i$a$b$b$a$a$a) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.w2.i$a$b$b$a$a$a) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o7 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = api.g5.k.a;
        o1 = ((api.w2.i$a$b$b$a$a$a) self).e;
        i2 = api.e.f.f5;
        o3 = new int[] {i2};
        i4 = api.e.f.w5;
        i6 = 16;
        i7 = 0;
        o7 = null;
        o2 = api.com.adguard.android.ui.activity.MainActivity.class;
        i5 = 0;
        o5 = null;
        api.g5.k.B(o0, o1, o2, o3, i4, o5, i6, o7);
        o0 = ((api.w2.i$a$b$b$a$a$a) self).i;
        ((api.y4.d) o0).dismiss();
        return;
    }
}

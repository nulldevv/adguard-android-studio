package lowered.o2;

/** SettingConfirmations.kt (o2.x0$b$a) */
public final class SettingConfirmations$b$a {
    /** Lp1/d; */
    public Object e;
    /** Lo2/z0; */
    public Object i;
    /** Lo2/x0; */
    public Object j;
    public String k;
    public int l;

    /** <init>(Lp1/d;Lo2/z0;Lo2/x0;Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        int iA1 = 0;
        ((api.o2.SettingConfirmations$b$a) self).e = arg1;
        ((api.o2.SettingConfirmations$b$a) self).i = arg2;
        ((api.o2.SettingConfirmations$b$a) self).j = arg3;
        ((api.o2.SettingConfirmations$b$a) self).k = arg4;
        ((api.o2.SettingConfirmations$b$a) self).l = arg5;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.o2.SettingConfirmations$b$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o2.SettingConfirmations$b$a) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.o2.SettingConfirmations$b$a) self).i;
                    o0 = ((api.o2.SettingHost) o0).k();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o1 = ((api.o2.SettingConfirmations$b$a) self).i;
                    o7 = ((api.o2.SettingHost) o1).i();
                    if (o7 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o2 = ((api.o2.SettingConfirmations$b$a) self).j;
                    o3 = api.C5.WeakHolder.$allocate();
                    ((api.C5.WeakHolder) o3).$init(o0);
                    o0 = ((api.o2.SettingConfirmations$b$a) self).e;
                    o4 = api.f7.q.e(o0);
                    o5 = ((api.o2.SettingConfirmations$b$a) self).k;
                    o0 = ((api.o2.SettingConfirmations$b$a) self).j;
                    o6 = api.o2.SettingConfirmations.f(o0);
                    o8 = api.o2.SettingConfirmations$b$a$a.e;
                    o9 = api.o2.SettingConfirmations$b$a$b.e;
                    o10 = api.o2.SettingConfirmations$b$a$c.$allocate();
                    o0 = ((api.o2.SettingConfirmations$b$a) self).j;
                    i1 = ((api.o2.SettingConfirmations$b$a) self).l;
                    o11 = ((api.o2.SettingConfirmations$b$a) self).e;
                    o12 = ((api.o2.SettingConfirmations$b$a) self).i;
                    ((api.o2.SettingConfirmations$b$a$c) o10).$init(o0, i1, o11, o12);
                    api.u2.RelatedToAnnoyanceFiltersConsentExtensions$g.e(o2, o3, o4, o5, o6, o7, o8, o9, o10);
                    return;
            }
        }
    }
}

package lowered.o2;

/** ProxySettingActions.kt (o2.f0$a) */
public final class ProxySettingActions$a {
    /** Lm3/P; */
    public Object e;
    /** Landroid/app/Activity; */
    public Object i;
    /** Lo2/z0; */
    public Object j;

    /** <init>(Lm3/P;Landroid/app/Activity;Lo2/z0;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.o2.ProxySettingActions$a) self).e = arg1;
        ((api.o2.ProxySettingActions$a) self).i = arg2;
        ((api.o2.ProxySettingActions$a) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lo2/z0;LI0/b$b;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.o2.ProxySettingActions$a.b(arg1, arg2);
        return;
    }

    /** b(Lo2/z0;LI0/b$b;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$host";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.o2.SettingHost) arg1).a();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.p2.SettingFlows) o0).a();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.o2.ActionRowProgress) o0).c();
                case 3:
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    arg2 = api.o2.ProxySettingActions$f0.a;
                    i0 = api.e.l.Xq;
                    api.o2.ProxySettingActions$f0.f(arg2, arg1, i0);
                    block = 15; continue;
                case 5:
                    i0 = ((api.I0.OrbotSupporter$b) arg2).a();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    arg2 = api.o2.ProxySettingActions$f0.a;
                    i0 = api.e.l.Vq;
                    api.o2.ProxySettingActions$f0.f(arg2, arg1, i0);
                    block = 15; continue;
                case 7:
                    o0 = ((api.I0.OrbotSupporter$b) arg2).b();
                    if (o0 == null) { block = 14; continue; }
                case 8:
                    i0 = api.N8.o.y(o0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 14; continue;
                case 10:
                    o0 = ((api.I0.OrbotSupporter$b) arg2).d();
                    if (o0 == null) { block = 14; continue; }
                case 11:
                    o0 = ((api.I0.OrbotSupporter$b) arg2).d();
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    if (i0 <= 0) { block = 14; continue; }
                case 12:
                    o0 = ((api.I0.OrbotSupporter$b) arg2).c();
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o0 = api.o2.ProxySettingActions$f0.a;
                    api.o2.ProxySettingActions$f0.d(o0, arg1, arg2);
                    block = 15; continue;
                case 14:
                    arg2 = api.o2.ProxySettingActions$f0.a;
                    i0 = api.e.l.Wq;
                    api.o2.ProxySettingActions$f0.f(arg2, arg1, i0);
                case 15:
                    return;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.o2.ProxySettingActions$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i3 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0;
        long l3 = 0L;
        o0 = api.o2.ProxySettingActions$f0.a;
        o1 = api.o2.ProxySettingActions$f0.a(o0);
        o2 = ((api.o2.ProxySettingActions$a) self).e;
        o0 = api.I0.OrbotSupporter$b.class;
        o0 = api.kotlin.jvm.internal.Reflection.b(o0);
        i3 = 1;
        o5 = new api.kotlin.reflect.KClass[i3];
        i3 = 0;
        o3 = null;
        ((Object[]) o5)[i3] = o0;
        o10 = api.o2.ProxySettingActions$a$a.e;
        i11 = 240;
        i12 = 0;
        o12 = null;
        l3 = 5000L;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        i9 = 0;
        o9 = null;
        o0 = api.m3.ChannelExtensions.b(o1, o2, l3, o5, o6, i7, i8, o9, o10, i11, o12);
        o0 = bridge.Runtime.cast(o0, api.I0.OrbotSupporter$b.class);
        o1 = ((api.o2.ProxySettingActions$a) self).i;
        o2 = ((api.o2.ProxySettingActions$a) self).j;
        o3 = api.o2.e0.$allocate();
        ((api.o2.e0) o3).$init(o2, o0);
        ((api.android.app.Activity) o1).runOnUiThread(o3);
        return;
    }
}

package lowered.o2;

/** LowLevelSettingsCatalog.kt (o2.a0$f) */
public final class LowLevelSettingsCatalog$f {
    /** Lo2/a0; */
    public Object e;

    /** <init>(Lo2/a0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.o2.LowLevelSettingsCatalog$f) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()Lo2/r0$a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o2.LowLevelSettingsCatalog$f) self).e;
                    o0 = api.o2.a0.i(o0);
                    i0 = ((api.y.DnsFilteringManager) o0).d2();
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = api.o2.RowSnack$a.$allocate();
                    i4 = api.e.l.ym;
                    i5 = api.e.l.xm;
                    o6 = api.o2.SettingRoute.$allocate();
                    i3 = api.e.f.v4;
                    ((api.o2.SettingRoute) o6).$init(i3, o2, i1, o2);
                    o8 = api.o2.SettingConfirmationRequest$b.a;
                    i9 = 8;
                    i10 = 0;
                    o10 = null;
                    i7 = 0;
                    o7 = null;
                    o3 = o0;
                    ((api.o2.RowSnack$a) o3).$init(i4, i5, o6, o7, o8, i9, o10);
                case 2:
                    o2 = o0;
                    block = 5; continue;
                case 3:
                    o0 = ((api.o2.LowLevelSettingsCatalog$f) self).e;
                    o0 = api.o2.a0.n(o0);
                    o0 = ((api.Y0.ProtectionSettingsManager) o0).w3();
                    o3 = api.com.adguard.android.storage.RoutingMode.ManualProxy;
                    if (o0 != o3) { block = 5; continue; }
                case 4:
                    o0 = api.o2.RowSnack$a.$allocate();
                    i5 = api.e.l.Em;
                    i6 = api.e.l.Fm;
                    o7 = api.o2.SettingRoute.$allocate();
                    i3 = api.e.f.o5;
                    ((api.o2.SettingRoute) o7).$init(i3, o2, i1, o2);
                    o8 = api.o2.SettingRoute.$allocate();
                    i3 = api.e.f.o5;
                    ((api.o2.SettingRoute) o8).$init(i3, o2, i1, o2);
                    i10 = 16;
                    i11 = 0;
                    o11 = null;
                    i9 = 0;
                    o9 = null;
                    o4 = o0;
                    ((api.o2.RowSnack$a) o4).$init(i5, i6, o7, o8, o9, i10, o11);
                    block = 2; continue;
                case 5:
                    return o2;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.LowLevelSettingsCatalog$f) self).a();
        return o0;
    }
}

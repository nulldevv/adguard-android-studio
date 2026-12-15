package lowered.o2;

/** LowLevelSettingsCatalog.kt (o2.a0$i) */
public final class LowLevelSettingsCatalog$i {
    /** Lo2/a0; */
    public Object e;

    /** <init>(Lo2/a0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.o2.LowLevelSettingsCatalog$i) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()Lo2/r0$a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o2.LowLevelSettingsCatalog$i) self).e;
                    o0 = api.o2.a0.k(o0);
                    o0 = ((api.J.HttpsFilteringManager) o0).B4();
                    i1 = ((api.J.HttpsFilteringState) o0).getHttpsFilteringEnabled();
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.J.HttpsFilteringState) o0).getCertificateInstalled();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.o2.RowSnack$a.$allocate();
                    i4 = api.e.l.Bm;
                    i5 = api.e.l.xm;
                    o6 = api.o2.SettingRoute.$allocate();
                    i1 = api.e.f.V4;
                    i3 = 2;
                    ((api.o2.SettingRoute) o6).$init(i1, o2, i3, o2);
                    o8 = api.o2.SettingConfirmationRequest$e.a;
                    i9 = 8;
                    i10 = 0;
                    o10 = null;
                    i7 = 0;
                    o7 = null;
                    o3 = o0;
                    ((api.o2.RowSnack$a) o3).$init(i4, i5, o6, o7, o8, i9, o10);
                    o2 = o0;
                    block = 5; continue;
                case 3:
                    i0 = ((api.J.HttpsFilteringState) o0).getCertificateInstalled();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o2 = api.o2.RowSnack$a.$allocate();
                    i4 = api.e.l.zm;
                    i5 = api.e.l.Am;
                    o8 = api.o2.SettingConfirmationRequest$d.a;
                    i9 = 12;
                    i10 = 0;
                    o10 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o3 = o2;
                    ((api.o2.RowSnack$a) o3).$init(i4, i5, o6, o7, o8, i9, o10);
                case 5:
                    return o2;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.LowLevelSettingsCatalog$i) self).a();
        return o0;
    }
}

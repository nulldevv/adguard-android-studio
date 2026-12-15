package lowered.I2;

/** ImportSettingsByLinkViewModel.kt (I2.L$i) */
public final class ImportSettingsByLinkViewModel$i {
    /** LI2/L; */
    public Object e;

    /** <init>(LI2/L;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.I2.ImportSettingsByLinkViewModel$i) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.ImportSettingsByLinkViewModel$i) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.ImportSettingsByLinkViewModel$i) self).e;
                    o0 = api.I2.ImportSettingsByLinkViewModel.b(o0);
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.ImportSettingsByLinkViewModel$f.class);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.I2.ImportSettingsByLinkViewModel$f) o0).f();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.m0.DataToImport) o0).d();
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o1 = api.java.lang.Boolean.FALSE;
                    ((api.J.HttpsFilteringSettingsFromLink) o0).b(o1);
                case 7:
                    return;
            }
        }
    }
}

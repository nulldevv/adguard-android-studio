package lowered.I2;

/** ImportSettingsByLinkViewModel.kt (I2.L$g) */
public final class ImportSettingsByLinkViewModel$g {
    /** Lm0/a; */
    public Object e;
    /** LI2/L; */
    public Object i;

    /** <init>(Lm0/a;LI2/L;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.ImportSettingsByLinkViewModel$g) self).e = arg1;
        ((api.I2.ImportSettingsByLinkViewModel$g) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.ImportSettingsByLinkViewModel$g) self).invoke();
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
                    o0 = ((api.I2.ImportSettingsByLinkViewModel$g) self).e;
                    o0 = ((api.m0.DataToImport) o0).d();
                    o0 = ((api.J.HttpsFilteringSettingsFromLink) o0).a();
                    o1 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.I2.ImportSettingsByLinkViewModel$g) self).i;
                    i0 = api.I2.ImportSettingsByLinkViewModel.a(o0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.I2.ImportSettingsByLinkViewModel$g) self).i;
                    o0 = ((api.I2.ImportSettingsByLinkViewModel) o0).getLiveData();
                    o1 = api.I2.ImportSettingsByLinkViewModel$c.a;
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    block = 4; continue;
                case 3:
                    o0 = ((api.I2.ImportSettingsByLinkViewModel$g) self).i;
                    o0 = api.I2.ImportSettingsByLinkViewModel.c(o0);
                    o1 = ((api.I2.ImportSettingsByLinkViewModel$g) self).e;
                    ((api.m0.ImpExSettingsByLinkManager) o0).c(o1);
                    o0 = ((api.I2.ImportSettingsByLinkViewModel$g) self).i;
                    o0 = ((api.I2.ImportSettingsByLinkViewModel) o0).getLiveData();
                    o1 = api.I2.ImportSettingsByLinkViewModel$e.a;
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                case 4:
                    return;
            }
        }
    }
}

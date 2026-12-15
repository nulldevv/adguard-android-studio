package lowered.I2;

/** AdGuardVPNIntegrationViewModel.kt (I2.e$e) */
public final class AdGuardVPNIntegrationViewModel$e {
    /** LI2/e; */
    public Object e;

    /** <init>(LI2/e;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.I2.AdGuardVPNIntegrationViewModel$e) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.AdGuardVPNIntegrationViewModel$e) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.I2.AdGuardVPNIntegrationViewModel.e();
                    o1 = "Request \'provide\' integration state received";
                    ((api.C3.Logger) o0).info(o1);
                    o0 = ((api.I2.AdGuardVPNIntegrationViewModel$e) self).e;
                    o0 = api.I2.AdGuardVPNIntegrationViewModel.d(o0);
                    o0 = ((api.n0.IntegrationManager) o0).u8();
                    o1 = ((api.I2.AdGuardVPNIntegrationViewModel$e) self).e;
                    o1 = api.I2.AdGuardVPNIntegrationViewModel.d(o1);
                    o1 = ((api.n0.IntegrationManager) o1).d5();
                    i2 = (o1 instanceof api.e3.IntegrationInfo$d ? 1 : 0);
                    if (i2 == 0) { block = 12; continue; }
                case 1:
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.n0.ProtectionFunctionalityState) o0).e();
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    i0 = -1;
                    block = 7; continue;
                case 6:
                    o1 = api.I2.AdGuardVPNIntegrationViewModel$e$a.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                case 7:
                    i1 = 1;
                    if (i0 == i1) { block = 11; continue; }
                case 8:
                    i1 = 2;
                    if (i0 == i1) { block = 10; continue; }
                case 9:
                    o0 = api.I2.AdGuardVPNIntegrationViewModel$b$f.a;
                    block = 28; continue;
                case 10:
                    o0 = api.I2.AdGuardVPNIntegrationViewModel$b$e.a;
                    block = 28; continue;
                case 11:
                    o0 = api.I2.AdGuardVPNIntegrationViewModel$b$d.a;
                    block = 28; continue;
                case 12:
                    i0 = (o1 instanceof api.e3.IntegrationInfo$c ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o0 = api.I2.AdGuardVPNIntegrationViewModel$b$c.a;
                    block = 28; continue;
                case 14:
                    i0 = (o1 instanceof api.e3.IntegrationInfo$a ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    o0 = api.I2.AdGuardVPNIntegrationViewModel$b$a.$allocate();
                    o1 = ((api.I2.AdGuardVPNIntegrationViewModel$e) self).e;
                    o1 = api.I2.AdGuardVPNIntegrationViewModel.f(o1);
                    o1 = ((api.a1.SettingsManager) o1).getUpdateChannel();
                    ((api.I2.AdGuardVPNIntegrationViewModel$b$a) o0).$init(o1);
                    block = 28; continue;
                case 16:
                    i0 = (o1 instanceof api.e3.IntegrationInfo$g ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    i0 = (o1 instanceof api.e3.IntegrationInfo$b ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    o0 = api.I2.AdGuardVPNIntegrationViewModel$b$b.a;
                    block = 28; continue;
                case 20:
                    i0 = (o1 instanceof api.e3.IntegrationInfo$f ? 1 : 0);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    o0 = api.I2.AdGuardVPNIntegrationViewModel$b$g.a;
                    block = 28; continue;
                case 22:
                    i0 = (o1 instanceof api.e3.IntegrationInfo$e ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    i0 = (o1 instanceof api.e3.IntegrationInfo$h ? 1 : 0);
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    o0 = api.I2.AdGuardVPNIntegrationViewModel$b$i.$allocate();
                    o1 = ((api.I2.AdGuardVPNIntegrationViewModel$e) self).e;
                    o1 = api.I2.AdGuardVPNIntegrationViewModel.f(o1);
                    o1 = ((api.a1.SettingsManager) o1).getUpdateChannel();
                    ((api.I2.AdGuardVPNIntegrationViewModel$b$i) o0).$init(o1);
                    block = 28; continue;
                case 26:
                    i0 = (o1 instanceof api.e3.IntegrationInfo$i ? 1 : 0);
                    if (i0 == 0) { block = 29; continue; }
                case 27:
                    o0 = api.I2.AdGuardVPNIntegrationViewModel$b$h.a;
                case 28:
                    o1 = ((api.I2.AdGuardVPNIntegrationViewModel$e) self).e;
                    o1 = api.I2.AdGuardVPNIntegrationViewModel.c(o1);
                    ((api.C5.OptionalHolder) o1).e(o0);
                    o0 = ((api.I2.AdGuardVPNIntegrationViewModel$e) self).e;
                    o0 = ((api.I2.AdGuardVPNIntegrationViewModel) o0).getIntegrationStateLiveData();
                    o1 = ((api.I2.AdGuardVPNIntegrationViewModel$e) self).e;
                    o1 = api.I2.AdGuardVPNIntegrationViewModel.c(o1);
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    return;
                case 29:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }
}

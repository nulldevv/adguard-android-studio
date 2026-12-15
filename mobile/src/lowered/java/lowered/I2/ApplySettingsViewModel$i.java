package lowered.I2;

/** ApplySettingsViewModel.kt (I2.j$i) */
public final class ApplySettingsViewModel$i {
    public String e;
    /** LI2/j; */
    public Object i;

    /** <init>(Ljava/lang/String;LI2/j;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.ApplySettingsViewModel$i) self).e = arg1;
        ((api.I2.ApplySettingsViewModel$i) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.ApplySettingsViewModel$i) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.ApplySettingsViewModel$i) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.I2.ApplySettingsViewModel$i) self).i;
                    o0 = ((api.I2.ApplySettingsViewModel) o0).getLiveData();
                    o1 = ((api.I2.ApplySettingsViewModel$i) self).i;
                    o1 = api.I2.ApplySettingsViewModel.d(o1);
                    o1 = ((api.C5.OptionalHolder) o1).a();
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    return;
                case 2:
                    o1 = ((api.I2.ApplySettingsViewModel$i) self).i;
                    o1 = api.I2.ApplySettingsViewModel.b(o1);
                    o0 = ((api.j.ApplySettingsManager) o1).b(o0);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.I2.ApplySettingsViewModel$i) self).i;
                    o0 = ((api.I2.ApplySettingsViewModel) o0).getLiveData();
                    o1 = api.I2.ApplySettingsViewModel$b.a;
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    return;
                case 4:
                    o1 = api.I2.ApplySettingsViewModel$f.$allocate();
                    ((api.I2.ApplySettingsViewModel$f) o1).$init(o0);
                    o2 = ((api.I2.ApplySettingsViewModel$i) self).i;
                    o3 = api.I2.ApplySettingsViewModel.e(o2);
                    api.I2.ApplySettingsViewModel.f(o2, o1, o0, o3);
                    o2 = ((api.I2.ApplySettingsViewModel$i) self).i;
                    o2 = api.I2.ApplySettingsViewModel.c(o2);
                    i2 = ((api.java.util.HashMap) o2).isEmpty();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.I2.ApplySettingsViewModel$i) self).i;
                    i2 = 0;
                    o2 = null;
                    api.I2.ApplySettingsViewModel.a(o1, o0, o2);
                    return;
                case 6:
                    o0 = ((api.I2.ApplySettingsViewModel$i) self).i;
                    o0 = api.I2.ApplySettingsViewModel.d(o0);
                    ((api.C5.OptionalHolder) o0).e(o1);
                    o0 = ((api.I2.ApplySettingsViewModel$i) self).i;
                    o0 = ((api.I2.ApplySettingsViewModel) o0).getLiveData();
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    return;
            }
        }
    }
}

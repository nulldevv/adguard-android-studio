package lowered.I2;

/** UpdatesViewModel.kt (I2.d0$j) */
public final class UpdatesViewModel$j {
    /** LI2/d0; */
    public Object e;

    /** <init>(LI2/d0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.I2.UpdatesViewModel$j) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.UpdatesViewModel$j) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.UpdatesViewModel$j) self).e;
                    o0 = ((api.I2.UpdatesViewModel) o0).getAndroidPermissionManager();
                    i0 = ((api.o.AndroidPermissionManager) o0).a();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.I2.UpdatesViewModel$j) self).e;
                    o0 = ((api.I2.UpdatesViewModel) o0).getAndroidPermissionManager();
                    i0 = ((api.o.AndroidPermissionManager) o0).b();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = i2;
                    block = 4; continue;
                case 3:
                    i0 = i1;
                case 4:
                    o3 = ((api.I2.UpdatesViewModel$j) self).e;
                    o3 = ((api.I2.UpdatesViewModel) o3).getProcessedFiltersUpdatesProblemsSnacks();
                    o4 = "snack about updating filters";
                    i3 = ((api.java.util.Set) o3).contains(o4);
                    i3 = i3 ^ i2;
                    o4 = api.I2.UpdatesViewModel$h.$allocate();
                    o5 = ((api.I2.UpdatesViewModel$j) self).e;
                    i5 = ((api.I2.UpdatesViewModel) o5).isFixAutoUpdatesSnackShown2();
                    if (i5 != 0) { block = 8; continue; }
                case 5:
                    if (i0 != 0) { block = 8; continue; }
                case 6:
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    i5 = i2;
                    block = 9; continue;
                case 8:
                    i5 = i1;
                case 9:
                    o6 = ((api.I2.UpdatesViewModel$j) self).e;
                    i6 = ((api.I2.UpdatesViewModel) o6).isFixAutoUpdatesSnackShown2();
                    if (i6 == 0) { block = 13; continue; }
                case 10:
                    if (i0 != 0) { block = 13; continue; }
                case 11:
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    i1 = i2;
                case 13:
                    ((api.I2.UpdatesViewModel$h) o4).$init(i5, i1);
                    o0 = ((api.I2.UpdatesViewModel$j) self).e;
                    o0 = api.I2.UpdatesViewModel.h(o0);
                    ((api.C5.OptionalHolder) o0).e(o4);
                    o0 = ((api.I2.UpdatesViewModel$j) self).e;
                    o0 = ((api.I2.UpdatesViewModel) o0).getSnackLiveData();
                    o1 = ((api.I2.UpdatesViewModel$j) self).e;
                    o1 = api.I2.UpdatesViewModel.h(o1);
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    return;
            }
        }
    }
}

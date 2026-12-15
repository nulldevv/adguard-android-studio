package lowered.I2;

/** BackgroundWorkStoryViewModel.kt (I2.n$a) */
public final class BackgroundWorkStoryViewModel$a {
    /** LI2/n; */
    public Object e;
    public boolean i;

    /** <init>(LI2/n;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.BackgroundWorkStoryViewModel$a) self).e = arg1;
        ((api.I2.BackgroundWorkStoryViewModel$a) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.BackgroundWorkStoryViewModel$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.BackgroundWorkStoryViewModel$a) self).e;
                    o0 = api.I2.BackgroundWorkStoryViewModel.c(o0);
                    i0 = ((api.o.AndroidPermissionManager) o0).b();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.I2.BackgroundWorkStoryViewModel$a) self).i;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.I2.BackgroundWorkStoryViewModel$a) self).e;
                    o1 = api.z.EventName.BackgroundServiceAllowed;
                    o2 = api.z.EventRefererPage.StayAlwaysProtectedStory;
                    ((api.M5.TelemetryViewModel) o0).a(o1, o2);
                case 4:
                    o0 = ((api.I2.BackgroundWorkStoryViewModel$a) self).e;
                    o0 = ((api.I2.BackgroundWorkStoryViewModel) o0).getCloseRequest();
                    o1 = api.e7.Unit.a;
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    return;
            }
        }
    }
}

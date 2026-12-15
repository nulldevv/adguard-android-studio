package lowered.I2;

/** PermissionsForAutoUpdateViewModel.kt (I2.O$c) */
public final class PermissionsForAutoUpdateViewModel$c {
    /** LI2/O; */
    public Object e;

    /** <init>(LI2/O;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.I2.PermissionsForAutoUpdateViewModel$c) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.PermissionsForAutoUpdateViewModel$c) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i0 = 0, i1 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.PermissionsForAutoUpdateViewModel$c) self).e;
                    o0 = ((api.I2.PermissionsForAutoUpdateViewModel) o0).getAndroidPermissionManager();
                    i0 = ((api.o.AndroidPermissionManager) o0).a();
                    o1 = ((api.I2.PermissionsForAutoUpdateViewModel$c) self).e;
                    o1 = ((api.I2.PermissionsForAutoUpdateViewModel) o1).getAndroidPermissionManager();
                    i1 = ((api.o.AndroidPermissionManager) o1).b();
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    o0 = api.I2.PermissionsForAutoUpdateViewModel$b$b.a;
                    block = 8; continue;
                case 3:
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = api.I2.PermissionsForAutoUpdateViewModel$b$a.a;
                    block = 8; continue;
                case 5:
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    o0 = api.I2.PermissionsForAutoUpdateViewModel$b$d.a;
                    block = 8; continue;
                case 7:
                    o0 = api.I2.PermissionsForAutoUpdateViewModel$b$c.a;
                case 8:
                    o1 = ((api.I2.PermissionsForAutoUpdateViewModel$c) self).e;
                    o1 = ((api.I2.PermissionsForAutoUpdateViewModel) o1).getPermissionsLiveData();
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o0);
                    o1 = api.I2.PermissionsForAutoUpdateViewModel$b$c.a;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 != 0) { block = 11; continue; }
                case 9:
                    o1 = api.I2.PermissionsForAutoUpdateViewModel$b$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    return;
                case 11:
                    o0 = ((api.I2.PermissionsForAutoUpdateViewModel$c) self).e;
                    o1 = api.I2.PermissionsForAutoUpdateViewModel.c(o0);
                    o0 = ((api.I2.PermissionsForAutoUpdateViewModel$c) self).e;
                    o0 = api.I2.PermissionsForAutoUpdateViewModel.d(o0);
                    o2 = ((api.m3.Threading) o0).getBackground();
                    o0 = api.I2.PermissionsForAutoUpdateViewModel$a.class;
                    o3 = api.kotlin.jvm.internal.Reflection.b(o0);
                    i4 = 1;
                    o5 = new api.kotlin.reflect.KClass[i4];
                    i4 = 0;
                    o4 = null;
                    ((Object[]) o5)[i4] = o3;
                    i11 = 464;
                    i12 = 0;
                    o12 = null;
                    l3 = 100L;
                    i6 = 0;
                    o6 = null;
                    i7 = 1;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    o1 = api.m3.ChannelExtensions.b(o1, o2, l3, o5, o6, i7, i8, o9, o10, i11, o12);
                    o1 = bridge.Runtime.cast(o1, api.I2.PermissionsForAutoUpdateViewModel$a.class);
                    if (o1 != null) { block = 13; continue; }
                case 12:
                    return;
                case 13:
                    o2 = ((api.I2.PermissionsForAutoUpdateViewModel$c) self).e;
                    o2 = api.I2.PermissionsForAutoUpdateViewModel.c(o2);
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    ((api.m3.Bus$e) o2).d(o0);
                    o0 = ((api.I2.PermissionsForAutoUpdateViewModel$c) self).e;
                    o2 = ((api.I2.PermissionsForAutoUpdateViewModel$a) o1).getEventName();
                    o1 = ((api.I2.PermissionsForAutoUpdateViewModel$a) o1).getRefererPage();
                    ((api.M5.TelemetryViewModel) o0).a(o2, o1);
                    return;
            }
        }
    }
}
